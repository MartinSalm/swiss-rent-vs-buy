import { Translations } from './translations';

export const de: Translations = {
  meta: {
    calculator: {
      title: 'Mieten oder kaufen in der Schweiz? Gratis-Rechner',
      description:
        'Wohnung oder Haus in der Schweiz mieten oder kaufen? Vergleichen Sie langfristig: Kaufnebenkosten aller 26 Kantone, Hypothek, Bankregeln und ETF-Anlage.',
    },
    invest: {
      title: 'Warum investieren, ob Mieter oder Eigentümer?',
      description:
        'Ob Miete oder Eigentum in der Schweiz: Was Sie mit Ihrem Ersparten machen, zählt so viel wie das Zuhause. Simulieren Sie den Zinseszinseffekt.',
    },
  },
  header: {
    eyebrow: 'Schweiz',
    title: 'Mieten oder kaufen?',
    lead: 'Vergleichen Sie, was aus Ihrem Geld wird, wenn Sie Mieter bleiben und Ihr Erspartes anlegen, oder wenn Sie Wohneigentum kaufen. Kaufnebenkosten und Regeln der Schweizer Banken inbegriffen.',
  },
  nav: {
    calculator: 'Rechner',
    invest: 'Warum investieren?',
  },
  language: {
    label: 'Sprache',
  },
  theme: {
    toLight: 'Zum hellen Modus wechseln',
    toDark: 'Zum dunklen Modus wechseln',
    light: '☀ Heller Modus',
    dark: '☾ Dunkler Modus',
  },
  status: {
    server: 'Server: {status}',
    checking: 'wird geprüft…',
    up: 'verfügbar',
    down: 'nicht verfügbar',
  },
  footer: {
    photoCredit: 'Foto: {author} / Unsplash',
  },
  sections: {
    prefilled: 'Vorausgefüllt',
  },
  units: {
    perYear: '/ Jahr',
    years: 'Jahre',
    percentPerYear: '% pro Jahr',
  },
  situation: {
    title: 'Ihre Situation',
    ownFundsLabel: 'Ihr verfügbares Erspartes (Eigenmittel)',
    ownFundsHint:
      'Das Geld, das Sie in den Kauf stecken würden: Erspartes, Wertschriften, Schenkung, Säule 3a… Wenn Sie Mieter bleiben, wird dieses Geld angelegt.',
    incomeLabel: 'Brutto-Jahreseinkommen des Haushalts',
    incomeHint:
      'Die Summe der Löhne vor Steuern und Sozialabgaben, pro Jahr, aller Personen, die kaufen.',
    pillar2Toggle: 'Ich verwende einen Teil meiner 2. Säule (Pensionskasse)',
    pillar2Hint:
      'Sie können Geld aus Ihrer Pensionskasse beziehen, um Ihr selbst bewohntes Eigentum zu kaufen, aber ein Teil der Eigenmittel muss aus anderen Ersparnissen stammen.',
    pillar2Label: 'Davon 2. Säule',
    rentLabel: 'Monatsmiete einer vergleichbaren Wohnung',
    rentHint:
      'Die Miete einer Wohnung, die der gekauften ähnlich ist (gleiche Grösse, gleiche Region). Wenn das gekaufte Objekt Ihrer jetzigen Wohnung ähnelt, geben Sie Ihre aktuelle Miete an.',
    budgetLabel: 'Monatliches Budget für Wohnen und Sparen',
    budgetHint:
      'Was Ihr Haushalt jeden Monat nach Steuern und laufenden Ausgaben für Wohnen und Sparen ausgeben kann. Beide Szenarien nutzen dasselbe Budget: Was nach der Miete oder den Eigentümerkosten übrig bleibt, wird angelegt.',
  },
  cantons: {
    aargau: 'Aargau',
    appenzellAusserrhoden: 'Appenzell Ausserrhoden',
    appenzellInnerrhoden: 'Appenzell Innerrhoden',
    baselLandschaft: 'Basel-Landschaft',
    baselStadt: 'Basel-Stadt',
    bern: 'Bern',
    fribourg: 'Freiburg',
    geneva: 'Genf',
    glarus: 'Glarus',
    graubuenden: 'Graubünden',
    jura: 'Jura',
    lucerne: 'Luzern',
    neuchatel: 'Neuenburg',
    nidwalden: 'Nidwalden',
    obwalden: 'Obwalden',
    schaffhausen: 'Schaffhausen',
    schwyz: 'Schwyz',
    solothurn: 'Solothurn',
    stGallen: 'St. Gallen',
    thurgau: 'Thurgau',
    ticino: 'Tessin',
    uri: 'Uri',
    valais: 'Wallis',
    vaud: 'Waadt',
    zug: 'Zug',
    zurich: 'Zürich',
  },
  home: {
    title: 'Die Immobilie',
    cantonLabel: 'Kanton',
    cantonAverage: 'Kantonsdurchschnitt ({canton})',
    priceLabel: 'Kaufpreis',
    surfaceLabel: 'Wohnfläche',
    surfacePlaceholder: 'z. B. 100',
    estimate: 'Preis und Miete schätzen',
    estimateWarning:
      'Schätzung für {place}: {pricePerM2} pro m² beim Kauf (Median der Inserate), {rentPerM2} pro m² und Monat zur Miete (amtliche Miete eines neuen Mietvertrags). Die Preise variieren stark je nach Zustand der Immobilie.',
    priceSource: 'Quelle Preis',
    rentSource: 'Quelle Miete',
    rentEstimateNote:
      'Aus dem Preis geschätzt, für {place}: amtliche Miete eines neuen Mietvertrags ({rentPerM2} pro m² und Monat) bei {pricePerM2} pro m² beim Kauf (Inserate). Das ist ein Kantonsdurchschnitt, und die Mieten unterscheiden sich stark von Ort zu Ort: Passen Sie den Wert an Ihre Region an. Dieser Betrag wiegt am stärksten auf dem Ergebnis.',
    openSurfaceHelper: 'Ich kenne den Preis nicht: anhand der Wohnfläche schätzen',
  },
  costs: {
    title: 'Kaufnebenkosten',
    hint: 'Einmalig zusätzlich zum Preis aus Ihren Eigenmitteln zu bezahlen: Die Bank finanziert sie nicht. Die offiziellen Sätze werden automatisch angewendet. Deaktivieren Sie, was Sie nicht betrifft.',
    source: 'Quelle',
    quotePlaceholder: 'Betrag der Offerte',
    quoteAriaLabel: 'Betrag der Notarofferte in Franken',
    officialTariff: 'Vorgeschlagener Betrag',
    haveQuote: 'Ich habe eine Offerte',
    basisPrice: 'des Preises',
    basisMortgage: 'des geliehenen Betrags',
    basisCantonalTax: 'der kantonalen Steuer',
    basisCantonRules: 'gemäss den Regeln des Kantons',
    basisOfficialTariff: 'offizieller kantonaler Tarif',
    basisEstimate: 'Schätzung',
    basisPrimaryResidence: 'wenn Preis ≤ {maxPrice}',
    transferTaxCantonalLabel: 'Steuer auf den Kauf – Kanton',
    transferTaxCantonalHint:
      'Einmalige Steuer an den Kanton, wenn eine Liegenschaft den Eigentümer wechselt (Handänderungssteuer). In Basel-Landschaft und Obwalden wird nur Ihre Hälfte gezählt, weil der Verkäufer die andere Hälfte bezahlt.',
    transferTaxCommunalLabel: 'Steuer auf den Kauf – Gemeinde',
    transferTaxCommunalHint:
      'Anteil derselben Steuer, der an die Gemeinde geht. Jede Gemeinde legt ihren Satz fest: Angezeigt wird das im kantonalen Gesetz erlaubte Maximum. Manche Gemeinden verlangen weniger oder gar nichts: dann deaktivieren. In Appenzell Ausserrhoden wird nur Ihre Hälfte gezählt, weil Käufer und Verkäufer diese Steuer dort normalerweise teilen.',
    landRegistryLabel: 'Eintragung als Eigentümer',
    landRegistryHint:
      'Amtliche Gebühren für die Eintragung Ihres Namens im Grundbuch, dem öffentlichen Register, das zeigt, wem welche Liegenschaft gehört. In Zürich, Basel-Stadt, Obwalden und Zug wird nur Ihre Hälfte gezählt, weil Käufer und Verkäufer diese Kosten dort normalerweise teilen. In Schwyz und Zug hängt die Gebühr vom Fall ab: Das ist eine Schätzung für eine Immobilie im Wert von 1 Million Franken.',
    mortgageNoteLabel: 'Sicherheit für die Bank',
    mortgageNoteHint:
      'Kosten für die Errichtung des Schuldbriefs, des Dokuments, mit dem die Immobilie der Bank als Sicherheit dient. Oft unnötig, wenn Sie den Schuldbrief des Verkäufers übernehmen: dann deaktivieren.',
    mortgageTaxLabel: 'Steuer auf die Hypothek',
    mortgageTaxHint:
      'Einmalige Steuer an den Kanton, wenn eine neue Sicherheit für die Bank errichtet wird (Registrierungsabgabe). Oft vermeidbar, wenn Sie den Schuldbrief des Verkäufers übernehmen: dann deaktivieren.',
    primaryResidenceLabel: 'Ermässigung Hauptwohnsitz',
    primaryResidenceHintFribourg:
      'Freiburg befreit einen Teil des Preises, wenn es Ihr erstes Eigenheim ist, Sie mindestens 2 Jahre darin wohnen und der Preis eine Obergrenze nicht übersteigt. Die Ermässigung sinkt stufenweise und entfällt dann ganz. Deaktivieren, wenn Sie schon Wohneigentum besassen oder es nicht Ihr Hauptwohnsitz ist.',
    primaryResidenceHintNeuchatel:
      'Neuenburg wendet einen reduzierten Satz an, wenn Sie dauerhaft in der Immobilie wohnen. Deaktivieren, wenn es nicht Ihr Hauptwohnsitz ist.',
    primaryResidenceHintGeneva:
      'Casatax: Genf senkt die Steuer auf den Kauf und halbiert die Steuer auf die Hypothek, wenn der Preis die Obergrenze nicht übersteigt und Sie mindestens 3 Jahre in der Immobilie wohnen. Deaktivieren, wenn es nicht Ihr Hauptwohnsitz ist.',
    primaryResidenceHintBern:
      'Bern besteuert die ersten 800 000 Franken des Preises nicht, wenn die Immobilie Ihr Hauptwohnsitz wird und Sie mindestens 2 Jahre ununterbrochen darin wohnen. Sie müssen ein Gesuch stellen. Deaktivieren, wenn es nicht Ihr Hauptwohnsitz ist.',
    primaryResidenceHintBaselLandschaft:
      'Basel-Landschaft erhebt diese Steuer beim Käufer nicht, wenn er dauernd selbst in der Immobilie wohnt. Deaktivieren, wenn es nicht Ihr Hauptwohnsitz ist.',
    primaryResidenceHintBaselStadt:
      'Basel-Stadt halbiert die Steuer, wenn Sie mindestens 6 Jahre selbst in der Immobilie wohnen. Deaktivieren, wenn das nicht auf Sie zutrifft.',
    primaryResidenceHintSolothurn:
      'Solothurn erhebt diese Steuer nicht auf dauernd selbst bewohntem Wohneigentum. Sie müssen vor der Beurkundung ein Gesuch stellen. Deaktivieren, wenn es nicht Ihr Hauptwohnsitz ist.',
    notaryLabel: 'Notar',
    notaryHint:
      'Der Notar verfasst den Kaufvertrag und lässt ihn unterzeichnen. Betrag gemäss offiziellem Notariatstarif des Kantons (inkl. MWST) für einen einfachen Kauf. Die Urkunde für die Sicherheit der Bank, Auslagen und Vorbereitungsarbeiten sind nicht enthalten: Verlangen Sie eine Offerte. In Zürich, Basel-Stadt, Basel-Landschaft und Obwalden wird nur Ihre Hälfte gezählt, weil Käufer und Verkäufer diese Kosten dort normalerweise teilen. Uri und Zug veröffentlichen keinen festen Betrag: Die Zahl ist eine Schätzung, in Uri nach dem Tarif des Notarenverbands, in Zug nach einem Beispiel für eine Immobilie im Wert von 1 Million Franken.',
  },
  assumptions: {
    title: 'Annahmen',
    hint: 'Vorgeschlagene Werte aus öffentlichen Quellen. Ändern Sie sie, um andere Szenarien zu testen.',
    horizonLabel: 'Vergleichsdauer',
    renterInvestments: 'Anlagen des Mieters',
    suggestedValue: 'Vorgeschlagener Wert: {value} %.',
    privateEstimate: 'private Schätzung',
    source: 'Quelle',
    resetTo: 'Zurück zu {value} %',
    mortgageInterestLabel: 'Hypothekarzins',
    mortgageInterestHint:
      'Der effektive Zinssatz Ihrer Hypothek, jedes Jahr auf den geliehenen Betrag bezahlt.',
    homeGrowthLabel: 'Anstieg der Immobilienpreise',
    homeGrowthHint: 'Um wie viel der Wert der Immobilie im Durchschnitt jedes Jahr steigt.',
    homeGrowthNote:
      'Die Preise schwanken je nach Periode stark und können mehrere Jahre in Folge sinken: Testen Sie für ein vorsichtiges Szenario einen geringeren Anstieg oder sogar einen Rückgang.',
    rentGrowthLabel: 'Anstieg der Mieten',
    rentGrowthHint: 'Um wie viel die Miete im Durchschnitt jedes Jahr steigt.',
    etfReturnLabel: 'Rendite der Anlagen (ETF)',
    pillar2InterestLabel: 'Verzinsung der 2. Säule',
    pillar2InterestHint:
      'Wenn Sie mieten, bleibt das Geld der 2. Säule in Ihrer Pensionskasse und wird mindestens zu diesem Satz verzinst.',
    maintenanceLabel: 'Unterhalt der Immobilie',
    maintenanceHint:
      'Reparaturen, Renovationen, Gebäudeversicherung… jedes Jahr vom Eigentümer bezahlt. Ein älteres oder renovationsbedürftiges Objekt verlangt oft mehr. Der Mieter hat diese Kosten nicht: Sie sind in der Miete enthalten.',
    msciWorldLabel: 'MSCI World (weltweite Aktien)',
    msciWorldHint:
      'Historische durchschnittliche Jahresrendite seit 1994: MSCI World Index in Franken, Dividenden reinvestiert, vor Fondskosten und Steuern. MSCI veröffentlicht sie zum Vergleich im Factsheet «MSCI World ex Switzerland (CHF)», Zeile «MSCI World». Die einzelnen Jahre schwanken stark um diesen Durchschnitt.',
    sp500Label: 'S&P 500 (US-Aktien)',
    sp500Hint:
      'Historische durchschnittliche Jahresrendite seit 1994, berechnet aus den von Robert Shiller veröffentlichten Kursen und Dividenden des S&P 500, zum Kurs der SNB in Franken umgerechnet. Bruttodividenden: etwas günstiger als der MSCI World (netto). Nur US-Unternehmen, mit Dollarrisiko. Die einzelnen Jahre schwanken stark um diesen Durchschnitt.',
  },
  comparison: {
    title: 'Mieten oder kaufen?',
    showResult: 'Detailliertes Ergebnis anzeigen',
    rentWins: 'Mieten bleibt über {years} Jahre günstiger',
    rentWinsDetail: 'Nach {years} Jahren bleibt mit Mieten und Anlegen rund {amount} mehr.',
    buyWinsFromStart: 'Kaufen ist von Anfang an günstiger',
    buyWinsAfter: 'Kaufen wird nach {years} Jahren günstiger',
    buyWinsDetail: 'Nach {years} Jahren bleibt mit Kaufen rund {amount} mehr.',
    unaffordableWarning:
      'Achtung: Mit diesen Beträgen würde die Bank die Finanzierung des Kaufs wahrscheinlich ablehnen (siehe unten).',
    monthlySavingsTitle: 'Monatlich angelegt (1. Jahr)',
    savingsRent: 'Mieten',
    savingsBuy: 'Kaufen',
    budgetTooLowWarning:
      'Das monatliche Budget deckt die Wohnkosten nicht: Die Differenz wird den Anlagen entnommen.',
    chartExplanation:
      'Nettovermögen pro Jahr. Kaufen: Wert der Immobilie minus Hypothek, plus Anlagen. Mieten: Anlagen und 2. Säule. In beiden Fällen wird angelegt, was vom monatlichen Budget nach den Wohnkosten übrig bleibt. Konstantes Budget, Schätzung ohne Steuern. Annahmen anpassbar.',
    calculationError: 'Berechnung nicht möglich: Prüfen Sie die eingegebenen Beträge und Sätze.',
    parametersError: 'Die Parameter des Kantons konnten nicht geladen werden.',
  },
  chart: {
    ariaLabel: 'Vermögen im Lauf der Jahre',
    buy: 'Kaufen',
    rent: 'Mieten und anlegen',
    years: 'Jahre',
    yearTooltip: 'Jahr {year}',
    seriesTooltip: '{series}: {amount}',
  },
  bank: {
    title: 'Was die Bank sagen würde',
    accepts: 'Die Bank dürfte zustimmen',
    refuses: 'Die Bank würde wahrscheinlich ablehnen',
    totalCosts: 'Zu bezahlende Kaufnebenkosten',
    mortgage: 'Geliehener Betrag',
    mortgageHint:
      'Die Hypothek: der Preis minus das, was von Ihren Eigenmitteln nach Bezahlung der Kaufnebenkosten übrig bleibt.',
    amortization: 'Pflichtamortisation',
    amortizationHint:
      'Betrag, der in den ersten 15 Jahren jedes Jahr zurückzuzahlen ist (Amortisation).',
    annualCost: 'Jährliche Kosten gemäss Bank',
    annualCostHint:
      'Zinsen zum kalkulatorischen Zinssatz + Unterhalt + Amortisation. Diese Zahl vergleicht die Bank mit Ihrem Einkommen, nicht das, was Sie tatsächlich bezahlen.',
    max: 'max.',
    min: 'min.',
    checkOwnFunds: 'Ihre Eigenmittel decken das Minimum und die Kosten',
    checkHardEquity: 'Genug Eigenmittel ausserhalb der 2. Säule',
    checkIncomeRatio: 'Die jährlichen Kosten bleiben tragbar',
  },
  rules: {
    title: 'Wie die Bank entscheidet',
    officialSource: 'offizielle Quelle',
    minOwnFundsTitle: 'Mindesteigenmittel',
    minOwnFundsText:
      'Sie bringen mindestens {rate} des Preises mit eigenem Geld auf, zuzüglich aller Kaufnebenkosten.',
    hardEquityTitle: 'Eigenmittel ausserhalb der 2. Säule',
    hardEquityText:
      'Mindestens {rate} des Preises muss aus Ihren Ersparnissen stammen, nicht aus Ihrer Pensionskasse.',
    notionalRateTitle: 'Kalkulatorischer Zinssatz',
    notionalRateText:
      'Auch wenn die aktuellen Zinsen tiefer sind, prüft die Bank, ob Sie bei einem Zinssatz von {rate} zahlen könnten, falls die Zinsen wieder steigen.',
    maxIncomeRatioTitle: 'Maximaler Anteil am Einkommen',
    maxIncomeRatioText:
      'Die von der Bank berechneten jährlichen Kosten (Zinsen zum kalkulatorischen Zinssatz, Unterhalt und Amortisation) dürfen {rate} Ihres Bruttoeinkommens nicht übersteigen.',
    amortizationTitle: 'Pflichtamortisation',
    amortizationValue: '{years} Jahre',
    amortizationText:
      'Innerhalb von {years} Jahren zahlen Sie das Darlehen zurück, bis es höchstens noch {fraction} des Preises beträgt. Der Rest kann unbefristet geliehen bleiben.',
    twoThirds: 'zwei Drittel (2/3)',
    half: 'die Hälfte',
  },
  disclaimer:
    'Unverbindliche Schätzung auf Grundlage der zitierten offiziellen Regeln, keine Finanzberatung. Jede Bank wendet ihre eigenen Kriterien an.',
  invest: {
    title: 'Warum investieren, ob Sie mieten oder kaufen',
    lead: 'Mieten oder kaufen entscheidet nicht alles. Über 20 oder 30 Jahre zählt, was Sie mit dem übrigen Geld machen, genauso viel wie die Wahl der Wohnung.',
    cashTitle: 'Ruhendes Geld verliert an Wert',
    cashBody:
      'Auf einem Sparkonto bringt Ihr Geld wenig ein. Mit der Inflation sinkt Jahr für Jahr, was Sie damit kaufen können, auch wenn der Kontostand gleich bleibt.',
    compoundTitle: 'Der Zinseszinseffekt erledigt die meiste Arbeit',
    compoundBody:
      'Die Gewinne eines Jahres bringen im nächsten Jahr selbst Ertrag. Anfangs ist der Effekt klein; nach 15 oder 20 Jahren können die Gewinne höher sein als das, was Sie eingezahlt haben. Die Zeit zählt oft mehr als der Startbetrag.',
    rentOrBuyTitle: 'Mieter oder Eigentümer: in beiden Fällen investieren',
    rentOrBuyBody:
      'Mieter legen das Eigenkapital an, das sie nicht in eine Wohnung gesteckt haben, und was vom Budget übrig bleibt. Eigentümer legen an, was nach Zinsen, Unterhalt und Amortisation übrig bleibt. Im Rechner gibt oft dieses angelegte Ersparte den Ausschlag.',
    backToCalculator: 'Mieten und Kaufen vergleichen →',
    simulatorTitle: 'Simulieren Sie Ihr Sparen',
    initialLabel: 'Startbetrag',
    monthlyLabel: 'Monatliche Einzahlung',
    yearsLabel: 'Dauer',
    indexLabel: 'Angelegt in',
    returnLabel: 'Durchschnittliche Jahresrendite',
    rateSource: 'Quelle der Rendite',
    resultTitle: 'Nach {years} Jahren',
    resultTitleOne: 'Nach 1 Jahr',
    resultGain: 'Unterschied zum Bargeld: {amount}',
    chartAriaLabel: 'Angelegte und als Bargeld gehaltene Ersparnisse über die Jahre',
    chartInvested: 'Angelegt',
    chartCash: 'Als Bargeld gehalten',
    explanation:
      'Angelegt: Das Kapital wächst jedes Jahr mit der gewählten Rendite, danach kommen die Einzahlungen des Jahres hinzu. Als Bargeld gehalten: die Summe der Einzahlungen, ohne Zinsen. Schätzung ohne Inflation, Gebühren und Steuern.',
    disclaimer:
      'Diese Zahlen sind Schätzungen auf Basis vergangener Renditen, die keine künftigen Renditen garantieren. Aktien können an Wert verlieren, besonders über kurze Zeiträume. Diese Seite erklärt Grundsätze und ist keine Anlageberatung.',
    returnOutOfRange: 'Die Rendite muss zwischen {min} und {max} % pro Jahr liegen.',
    error: 'Berechnung nicht möglich: Prüfen Sie die eingegebenen Beträge.',
  },
};
