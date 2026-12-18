package ch.rentvsbuy.importer.snb;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public final class SnbCsvParser {

	private static final String DATA_HEADER = "Date;D0;D1;Value";
	private static final String BYTE_ORDER_MARK = "﻿";
	private static final int DATE_COLUMN = 0;
	private static final int VALUE_COLUMN = 3;

	private SnbCsvParser() {
	}

	public static List<SnbObservation> parse(String csv) {
		List<String> lines = csv.replace(BYTE_ORDER_MARK, "").lines().map(line -> line.replace("\"", "")).toList();
		int headerIndex = lines.indexOf(DATA_HEADER);
		if (headerIndex < 0) {
			throw new IllegalStateException("SNB CSV has no data header '" + DATA_HEADER + "'");
		}
		List<SnbObservation> observations = new ArrayList<>();
		for (String line : lines.subList(headerIndex + 1, lines.size())) {
			if (line.isBlank()) {
				continue;
			}
			String[] columns = line.split(";", -1);
			if (columns.length <= VALUE_COLUMN || columns[VALUE_COLUMN].isBlank()) {
				continue;
			}
			observations.add(toObservation(columns, line));
		}
		if (observations.isEmpty()) {
			throw new IllegalStateException("SNB CSV contains no observation");
		}
		return observations;
	}

	private static SnbObservation toObservation(String[] columns, String line) {
		try {
			return new SnbObservation(YearMonth.parse(columns[DATE_COLUMN]), new BigDecimal(columns[VALUE_COLUMN]));
		}
		catch (DateTimeParseException | NumberFormatException exception) {
			throw new IllegalStateException("Unreadable SNB CSV line: " + line, exception);
		}
	}

}
