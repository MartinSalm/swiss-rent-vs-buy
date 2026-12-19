import { Translations } from './translations';

export const en: Translations = {
  meta: {
    calculator: {
      title: 'Rent or buy in Switzerland? Free calculator',
      description:
        'Should you rent or buy a home in Switzerland? Compare over time: purchase costs in all 26 cantons, mortgage, bank rules and investing in ETFs.',
    },
    invest: {
      title: 'Why invest, whether you rent or buy?',
      description:
        'Renting or owning in Switzerland, what you do with your savings matters as much as your home. Simulate the effect of compound growth.',
    },
  },
  header: {
    eyebrow: 'Switzerland',
    title: 'Rent or buy?',
    lead: 'Compare what happens to your money if you keep renting and invest your savings, or if you buy a home. Purchase costs and Swiss bank rules included.',
  },
  nav: {
    calculator: 'Calculator',
    invest: 'Why invest?',
  },
  language: {
    label: 'Language',
  },
  theme: {
    toLight: 'Switch to light mode',
    toDark: 'Switch to dark mode',
    light: '☀ Light mode',
    dark: '☾ Dark mode',
  },
  status: {
    server: 'Server: {status}',
    checking: 'checking…',
    up: 'available',
    down: 'unavailable',
  },
  footer: {
    photoCredit: 'Photo: {author} / Unsplash',
  },
  sections: {
    prefilled: 'Pre-filled',
  },
  units: {
    perYear: '/ year',
    years: 'years',
    percentPerYear: '% per year',
  },
  situation: {
    title: 'Your situation',
    ownFundsLabel: 'Your available savings (own funds)',
    ownFundsHint:
      'The money you would put into the purchase: savings, securities, gifts, pillar 3a… If you keep renting, this is the money that gets invested.',
    incomeLabel: 'Gross annual household income',
    incomeHint:
      'Total yearly salaries before taxes and social contributions, of everyone buying the home.',
    pillar2Toggle: 'I use part of my pillar 2 (pension fund)',
    pillar2Hint:
      'You can withdraw money from your pension fund to buy your main home, but part of the down payment must come from other savings.',
    pillar2Label: 'Of which pillar 2',
    rentLabel: 'Monthly rent for a comparable home',
    rentHint:
      'The rent for a home similar to the one you would buy (same size, same area). If the home you buy is like yours, enter your current rent.',
    budgetLabel: 'Monthly budget for housing and savings',
    budgetHint:
      'What your household can spend each month on housing and savings, after taxes and everyday expenses. Both scenarios use the same budget: what is left after the rent or the owner costs is invested.',
  },
  cantons: {
    aargau: 'Aargau',
    appenzellAusserrhoden: 'Appenzell Ausserrhoden',
    appenzellInnerrhoden: 'Appenzell Innerrhoden',
    baselLandschaft: 'Basel-Landschaft',
    baselStadt: 'Basel-Stadt',
    bern: 'Bern',
    fribourg: 'Fribourg',
    geneva: 'Geneva',
    glarus: 'Glarus',
    graubuenden: 'Graubünden',
    jura: 'Jura',
    lucerne: 'Lucerne',
    neuchatel: 'Neuchâtel',
    nidwalden: 'Nidwalden',
    obwalden: 'Obwalden',
    schaffhausen: 'Schaffhausen',
    schwyz: 'Schwyz',
    solothurn: 'Solothurn',
    stGallen: 'St. Gallen',
    thurgau: 'Thurgau',
    ticino: 'Ticino',
    uri: 'Uri',
    valais: 'Valais',
    vaud: 'Vaud',
    zug: 'Zug',
    zurich: 'Zurich',
  },
  home: {
    title: 'The home',
    cantonLabel: 'Canton',
    cantonAverage: 'Canton average ({canton})',
    priceLabel: 'Home price',
    surfaceLabel: 'Living area',
    surfacePlaceholder: 'e.g. 100',
    estimate: 'Estimate price and rent',
    estimateWarning:
      'Estimate for {place}: {pricePerM2} per m² to buy (median listing price), {rentPerM2} per m² per month to rent (official rent of a recent lease). Prices vary widely with the condition of the property.',
    priceSource: 'price source',
    rentSource: 'rent source',
    rentEstimateNote:
      'Estimated from the price, for {place}: official rent of a recent lease ({rentPerM2} per m² per month) for {pricePerM2} per m² to buy (listings). This is a canton average and rents vary widely from one town to another: adjust it for your area. This amount weighs most on the result.',
    openSurfaceHelper: "I don't know the price: estimate from the living area",
  },
  costs: {
    title: 'Purchase costs',
    hint: "Paid once, on top of the price, out of your own funds: the bank doesn't finance them. Official rates apply automatically. Untick what doesn't apply to you.",
    source: 'source',
    quotePlaceholder: 'Quote amount',
    quoteAriaLabel: "Notary's quote in francs",
    officialTariff: 'Suggested amount',
    haveQuote: 'I have a quote',
    basisPrice: 'of the price',
    basisMortgage: 'of the amount borrowed',
    basisCantonalTax: 'of the cantonal tax',
    basisCantonRules: 'under cantonal rules',
    basisOfficialTariff: 'official cantonal tariff',
    basisEstimate: 'estimate',
    basisPrimaryResidence: 'if price ≤ {maxPrice}',
    transferTaxCantonalLabel: 'Purchase tax – canton',
    transferTaxCantonalHint:
      'A one-off tax paid to the canton when a property changes owner (property transfer tax). In Basel-Landschaft and Obwalden, only your half is counted, as the seller pays the other half.',
    transferTaxCommunalLabel: 'Purchase tax – municipality',
    transferTaxCommunalHint:
      "The municipality's share of the same tax. Each municipality sets its own rate: the one shown is the maximum allowed by cantonal law. Some municipalities charge less, or nothing at all: untick it if that is your case. In Appenzell Ausserrhoden, only your half is counted, as buyer and seller normally share this cost there.",
    landRegistryLabel: 'Registration as owner',
    landRegistryHint:
      'Official fees to register your name in the land register, the public record of who owns each property. In Zurich, Basel-Stadt, Obwalden and Zug, only your half is counted, as buyer and seller normally share this cost there. In Schwyz and Zug the fee depends on the case: this is an estimate for a home worth CHF 1 million.',
    mortgageNoteLabel: 'Security for the bank',
    mortgageNoteHint:
      "Fees to create the mortgage note, the document that pledges the home to the bank as security. Often unnecessary if you take over the seller's: untick it then.",
    mortgageTaxLabel: 'Mortgage tax',
    mortgageTaxHint:
      "A one-off tax paid to the canton when new security is created for the bank (registration duty). Often avoidable if you take over the seller's mortgage note: untick it then.",
    primaryResidenceLabel: 'Main home reduction',
    primaryResidenceHintFribourg:
      'Fribourg exempts part of the price if this is your first home, you live in it for at least 2 years and the price does not exceed a ceiling. The reduction shrinks in steps, then disappears. Untick it if you have owned a home before or if this is not your main home.',
    primaryResidenceHintNeuchatel:
      'Neuchâtel applies a reduced rate if you live in the home on a lasting basis. Untick it if this is not your main home.',
    primaryResidenceHintGeneva:
      'Casatax: Geneva reduces the purchase tax and halves the mortgage tax if the price does not exceed the ceiling and you live in the home for at least 3 years. Untick it if this is not your main home.',
    primaryResidenceHintBern:
      'Bern does not tax the first CHF 800,000 of the price if the home becomes your main residence and you live in it for at least 2 years without a break. You must apply for it. Untick it if this is not your main home.',
    primaryResidenceHintBaselLandschaft:
      'Basel-Landschaft does not charge the buyer this tax on a home they live in permanently. Untick it if this is not your main home.',
    primaryResidenceHintBaselStadt:
      'Basel-Stadt halves the tax if you live in the home yourself for at least 6 years. Untick it if that is not your case.',
    primaryResidenceHintSolothurn:
      'Solothurn does not charge this tax on a home you live in permanently. You must apply for it before signing the deed. Untick it if this is not your main home.',
    notaryLabel: 'Notary',
    notaryHint:
      "The notary drafts the deed of sale and has it signed. Amount based on the official notary tariff of the canton (VAT included), for a simple sale. The deed securing the mortgage, expenses and preparation work are not included: ask for a quote. In Zurich, Basel-Stadt, Basel-Landschaft and Obwalden, only your half is counted, as buyer and seller normally share this cost there. Uri and Zug publish no fixed amount: the figure is an estimate, based on the notaries' association tariff in Uri and on an example for a home worth CHF 1 million in Zug.",
  },
  assumptions: {
    title: 'Assumptions',
    hint: 'Values suggested from public sources. Change them to test other scenarios.',
    horizonLabel: 'Comparison period',
    renterInvestments: "Renter's investments",
    suggestedValue: 'Suggested value: {value} %.',
    privateEstimate: 'private estimate',
    source: 'source',
    resetTo: 'Back to {value} %',
    mortgageInterestLabel: 'Mortgage rate',
    mortgageInterestHint:
      'The actual interest rate of your mortgage, paid every year on the amount borrowed.',
    homeGrowthLabel: 'Home price growth',
    homeGrowthHint: 'How much the value of the home rises on average each year.',
    homeGrowthNote:
      'Prices vary widely over time and can fall several years in a row: try a lower rise, or even a fall, for a cautious scenario.',
    rentGrowthLabel: 'Rent growth',
    rentGrowthHint: 'How much the rent rises on average each year.',
    etfReturnLabel: 'Investment return (ETF)',
    pillar2InterestLabel: 'Pillar 2 interest',
    pillar2InterestHint:
      'If you rent, your pillar 2 money stays in your pension fund and earns at least this rate.',
    maintenanceLabel: 'Home maintenance',
    maintenanceHint:
      "Repairs, renovations, building insurance… paid every year by the owner. An older property or one needing renovation often costs more. Renters don't have these costs: they are included in the rent.",
    msciWorldLabel: 'MSCI World (global equities)',
    msciWorldHint:
      'Historical average annual return since 1994: MSCI World index in francs, dividends reinvested, before fund fees and taxes. MSCI publishes it for comparison on the "MSCI World ex Switzerland (CHF)" factsheet, "MSCI World" row. Actual years vary widely around this average.',
    sp500Label: 'S&P 500 (US equities)',
    sp500Hint:
      'Historical average annual return since 1994, calculated from S&P 500 prices and dividends published by Robert Shiller, converted to francs at the SNB exchange rate. Gross dividends: slightly more favourable than the MSCI World (net). US companies only, with dollar risk. Actual years vary widely around this average.',
  },
  comparison: {
    title: 'Rent or buy?',
    showResult: 'See the detailed result',
    rentWins: 'Renting stays better over {years} years',
    rentWinsDetail: 'After {years} years, renting and investing leaves about {amount} more.',
    buyWinsFromStart: 'Buying is better from the start',
    buyWinsAfter: 'Buying becomes better after {years} years',
    buyWinsDetail: 'After {years} years, buying leaves about {amount} more.',
    unaffordableWarning:
      'Warning: with these amounts, the bank would probably refuse to finance the purchase (see below).',
    monthlySavingsTitle: 'Invested each month (year 1)',
    savingsRent: 'Renting',
    savingsBuy: 'Buying',
    budgetTooLowWarning:
      'The monthly budget does not cover the housing costs: the difference is taken from the investments.',
    chartExplanation:
      'Net worth each year. Buying: home value minus the mortgage, plus investments. Renting: investments and pillar 2. In both cases, what is left of the monthly budget after housing costs is invested. Constant budget, estimate without taxes. Assumptions can be changed.',
    calculationError: 'Calculation failed: check the amounts and rates entered.',
    parametersError: 'Could not load the canton parameters.',
  },
  chart: {
    ariaLabel: 'Net worth over the years',
    buy: 'Buy',
    rent: 'Rent and invest',
    years: 'Years',
    yearTooltip: 'Year {year}',
    seriesTooltip: '{series}: {amount}',
  },
  bank: {
    title: 'What the bank would say',
    accepts: 'The bank should accept',
    refuses: 'The bank would probably refuse',
    totalCosts: 'Purchase costs to pay',
    mortgage: 'Amount borrowed',
    mortgageHint:
      'The mortgage: the price minus what is left of your own funds once purchase costs are paid.',
    amortization: 'Mandatory repayment',
    amortizationHint: 'Amount to repay each year during the first 15 years (amortization).',
    annualCost: 'Annual cost according to the bank',
    annualCostHint:
      'Interest at the stress-test rate + maintenance + repayment. This is the figure the bank compares with your income, not what you will actually pay.',
    max: 'max.',
    min: 'min.',
    checkOwnFunds: 'Your own funds cover the minimum and the costs',
    checkHardEquity: 'Enough own funds outside pillar 2',
    checkIncomeRatio: 'The annual cost stays affordable',
  },
  rules: {
    title: 'How the bank decides',
    officialSource: 'official source',
    minOwnFundsTitle: 'Minimum own funds',
    minOwnFundsText:
      'You put in at least {rate} of the price with your own money, plus all purchase costs.',
    hardEquityTitle: 'Own funds outside pillar 2',
    hardEquityText:
      'At least {rate} of the price must come from your savings, not from your pension fund.',
    notionalRateTitle: 'Stress-test rate',
    notionalRateText:
      'Even if current rates are lower, the bank checks that you could pay at a rate of {rate}, in case rates go back up.',
    maxIncomeRatioTitle: 'Maximum share of income',
    maxIncomeRatioText:
      'The annual cost calculated by the bank (interest at the stress-test rate, maintenance and repayment) must not exceed {rate} of your gross income.',
    amortizationTitle: 'Mandatory repayment',
    amortizationValue: '{years} years',
    amortizationText:
      'Within {years} years, you repay the loan until it no longer exceeds {fraction} of the price. The rest can stay borrowed with no time limit.',
    twoThirds: 'two thirds (2/3)',
    half: 'half',
  },
  disclaimer:
    'Indicative estimate based on the official rules cited, not financial advice. Each bank applies its own criteria.',
  invest: {
    title: 'Why invest, whether you rent or buy',
    lead: "Renting or buying doesn't decide everything. Over 20 or 30 years, what you do with the money left over matters as much as your choice of home.",
    cashTitle: 'Idle money loses value',
    cashBody:
      'In a savings account, your money earns little. With inflation, what it can buy shrinks year after year, even if the balance stays the same.',
    compoundTitle: 'Compound growth does most of the work',
    compoundBody:
      "One year's gains earn returns of their own the next year. The effect is small at first; after 15 or 20 years, the gains can exceed what you paid in. Time often matters more than the starting amount.",
    rentOrBuyTitle: 'Renter or owner: invest either way',
    rentOrBuyBody:
      "A renter invests the down payment they didn't put into a home, plus what's left of their budget. An owner invests what's left after interest, maintenance and amortization. In the calculator, this invested savings is often what tips the balance.",
    backToCalculator: 'Compare renting and buying →',
    simulatorTitle: 'Simulate your savings',
    initialLabel: 'Starting amount',
    monthlyLabel: 'Monthly contribution',
    yearsLabel: 'Duration',
    indexLabel: 'Invested in',
    returnLabel: 'Average annual return',
    rateSource: 'Return source',
    resultTitle: 'After {years} years',
    resultTitleOne: 'After 1 year',
    resultGain: 'Difference from cash: {amount}',
    chartAriaLabel: 'Savings invested and kept in cash over the years',
    chartInvested: 'Invested',
    chartCash: 'Kept in cash',
    explanation:
      "Invested: the capital grows each year at the chosen return, then that year's contributions are added. Kept in cash: the sum of contributions, without interest. Estimate without inflation, fees or taxes.",
    disclaimer:
      'These figures are estimates based on past returns, which do not guarantee future returns. Shares can lose value, especially over short periods. This page explains principles and is not investment advice.',
    returnOutOfRange: 'The return must be between {min} and {max} % per year.',
    error: 'Calculation failed: check the amounts entered.',
  },
};
