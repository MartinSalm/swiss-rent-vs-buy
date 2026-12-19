import { Translations } from './translations';

export const it: Translations = {
  meta: {
    calculator: {
      title: 'Affittare o comprare in Svizzera? Calcolatore gratuito',
      description:
        "Meglio affittare o comprare casa in Svizzera? Confrontate nel tempo: costi d'acquisto dei 26 cantoni, ipoteca, regole delle banche e investimento in ETF.",
    },
    invest: {
      title: 'Perché investire, da inquilini o proprietari?',
      description:
        "Inquilini o proprietari in Svizzera: ciò che fate dei risparmi conta quanto la casa. Simulate l'effetto dell'interesse composto.",
    },
  },
  header: {
    eyebrow: 'Svizzera',
    title: 'Affittare o comprare?',
    lead: "Confrontate cosa succede al vostro denaro se restate in affitto e investite i risparmi, oppure se acquistate un'abitazione. Costi d'acquisto e regole delle banche svizzere inclusi.",
  },
  nav: {
    calculator: 'Calcolatore',
    invest: 'Perché investire?',
  },
  language: {
    label: 'Lingua',
  },
  theme: {
    toLight: 'Passa alla modalità chiara',
    toDark: 'Passa alla modalità scura',
    light: '☀ Modalità chiara',
    dark: '☾ Modalità scura',
  },
  status: {
    server: 'Server: {status}',
    checking: 'verifica…',
    up: 'disponibile',
    down: 'non disponibile',
  },
  footer: {
    photoCredit: 'Foto: {author} / Unsplash',
  },
  sections: {
    prefilled: 'Precompilato',
  },
  units: {
    perYear: '/ anno',
    years: 'anni',
    percentPerYear: '% annuo',
  },
  situation: {
    title: 'La vostra situazione',
    ownFundsLabel: 'I vostri risparmi disponibili (fondi propri)',
    ownFundsHint:
      "Il denaro che mettereste nell'acquisto: risparmi, titoli, donazione, 3° pilastro… Se restate in affitto, è questo denaro a essere investito.",
    incomeLabel: 'Reddito lordo annuo del nucleo familiare',
    incomeHint:
      "Il totale dei salari prima di imposte e oneri sociali, all'anno, di tutte le persone che acquistano.",
    pillar2Toggle: 'Utilizzo una parte del mio 2° pilastro (cassa pensione)',
    pillar2Hint:
      "Potete prelevare denaro dalla cassa pensione per acquistare l'abitazione principale, ma una parte dei fondi propri deve provenire da altri risparmi.",
    pillar2Label: 'Di cui 2° pilastro',
    rentLabel: "Affitto mensile di un'abitazione simile",
    rentHint:
      "L'affitto di un'abitazione simile a quella che acquistereste (stessa grandezza, stessa regione). Se l'abitazione acquistata somiglia alla vostra, indicate il vostro affitto attuale.",
    budgetLabel: 'Budget mensile per alloggio e risparmio',
    budgetHint:
      "Quanto la vostra economia domestica può destinare ogni mese all'alloggio e al risparmio, dopo imposte e spese correnti. Entrambi gli scenari usano lo stesso budget: ciò che resta dopo l'affitto o i costi del proprietario viene investito.",
  },
  cantons: {
    aargau: 'Argovia',
    appenzellAusserrhoden: 'Appenzello Esterno',
    appenzellInnerrhoden: 'Appenzello Interno',
    baselLandschaft: 'Basilea Campagna',
    baselStadt: 'Basilea Città',
    bern: 'Berna',
    fribourg: 'Friburgo',
    geneva: 'Ginevra',
    glarus: 'Glarona',
    graubuenden: 'Grigioni',
    jura: 'Giura',
    lucerne: 'Lucerna',
    neuchatel: 'Neuchâtel',
    nidwalden: 'Nidvaldo',
    obwalden: 'Obvaldo',
    schaffhausen: 'Sciaffusa',
    schwyz: 'Svitto',
    solothurn: 'Soletta',
    stGallen: 'San Gallo',
    thurgau: 'Turgovia',
    ticino: 'Ticino',
    uri: 'Uri',
    valais: 'Vallese',
    vaud: 'Vaud',
    zug: 'Zugo',
    zurich: 'Zurigo',
  },
  home: {
    title: "L'abitazione",
    cantonLabel: 'Cantone',
    cantonAverage: 'Media cantonale ({canton})',
    priceLabel: "Prezzo dell'abitazione",
    surfaceLabel: 'Superficie abitabile',
    surfacePlaceholder: 'es. 100',
    estimate: 'Stimare prezzo e affitto',
    estimateWarning:
      "Stima per {place}: {pricePerM2} al m² all'acquisto (prezzo mediano degli annunci), {rentPerM2} al m² al mese in affitto (affitto ufficiale di un contratto recente). I prezzi variano molto secondo lo stato dell'immobile.",
    priceSource: 'fonte prezzo',
    rentSource: 'fonte affitto',
    rentEstimateNote:
      "Stimato dal prezzo, per {place}: affitto ufficiale di un contratto recente ({rentPerM2} al m² al mese) per {pricePerM2} al m² all'acquisto (annunci). È una media cantonale e gli affitti variano molto da una città all'altra: adattatela alla vostra regione. È l'importo che pesa di più sul risultato.",
    openSurfaceHelper: 'Non conosco il prezzo: stimarlo dalla superficie',
  },
  costs: {
    title: "Costi d'acquisto",
    hint: 'Pagati una sola volta, oltre al prezzo, con i vostri fondi propri: la banca non li finanzia. I tassi ufficiali si applicano automaticamente. Deselezionate ciò che non vi riguarda.',
    source: 'fonte',
    quotePlaceholder: 'Importo del preventivo',
    quoteAriaLabel: 'Importo del preventivo del notaio in franchi',
    officialTariff: 'Importo proposto',
    haveQuote: 'Ho un preventivo',
    basisPrice: 'del prezzo',
    basisMortgage: "dell'importo preso in prestito",
    basisCantonalTax: "dell'imposta cantonale",
    basisCantonRules: 'secondo le regole del cantone',
    basisOfficialTariff: 'tariffa ufficiale del cantone',
    basisEstimate: 'stima',
    basisPrimaryResidence: 'se prezzo ≤ {maxPrice}',
    transferTaxCantonalLabel: "Imposta sull'acquisto – cantone",
    transferTaxCantonalHint:
      'Imposta pagata una sola volta al cantone quando un immobile cambia proprietario (imposta sul trapasso di proprietà). A Basilea Campagna e Obvaldo è contata solo la vostra metà, perché il venditore paga l’altra metà.',
    transferTaxCommunalLabel: "Imposta sull'acquisto – comune",
    transferTaxCommunalHint:
      'Quota della stessa imposta che spetta al comune. Ogni comune fissa il proprio tasso: quello indicato è il massimo consentito dalla legge cantonale. Alcuni comuni chiedono meno, o nulla: in tal caso deselezionate. Ad Appenzello Esterno è contata solo la vostra metà, perché acquirente e venditore vi dividono di norma questa imposta.',
    landRegistryLabel: 'Iscrizione come proprietario',
    landRegistryHint:
      'Tasse ufficiali per iscrivere il vostro nome nel registro fondiario, il registro pubblico che indica a chi appartiene ogni immobile. A Zurigo, Basilea Città, Obvaldo e Zugo è contata solo la vostra metà, perché acquirente e venditore vi dividono di norma questi costi. A Svitto e Zugo la tassa dipende dal caso: è una stima per un immobile da 1 milione di franchi.',
    mortgageNoteLabel: 'Garanzia per la banca',
    mortgageNoteHint:
      "Costi per costituire la cartella ipotecaria, il documento che dà l'abitazione in garanzia alla banca. Spesso inutile se riprendete quella del venditore: in tal caso deselezionate.",
    mortgageTaxLabel: "Imposta sull'ipoteca",
    mortgageTaxHint:
      'Imposta pagata una sola volta al cantone quando si costituisce una nuova garanzia per la banca (tassa di registro). Spesso evitabile se riprendete la cartella ipotecaria del venditore: in tal caso deselezionate.',
    primaryResidenceLabel: 'Riduzione residenza principale',
    primaryResidenceHintFribourg:
      'Friburgo esenta una parte del prezzo se è la vostra prima abitazione, se vi abitate per almeno 2 anni e se il prezzo non supera un limite massimo. La riduzione diminuisce a scaglioni, poi scompare. Deselezionate se siete già stati proprietari o se non è la vostra residenza principale.',
    primaryResidenceHintNeuchatel:
      "Neuchâtel applica un'aliquota ridotta se abitate stabilmente nell'immobile. Deselezionate se non è la vostra residenza principale.",
    primaryResidenceHintGeneva:
      "Casatax: Ginevra riduce l'imposta sull'acquisto e dimezza l'imposta sull'ipoteca se il prezzo non supera il limite massimo e abitate nell'immobile per almeno 3 anni. Deselezionate se non è la vostra residenza principale.",
    primaryResidenceHintBern:
      "Berna non tassa i primi 800 000 franchi del prezzo se l'abitazione diventa la vostra residenza principale e vi abitate per almeno 2 anni senza interruzioni. Occorre farne richiesta. Deselezionate se non è la vostra residenza principale.",
    primaryResidenceHintBaselLandschaft:
      "Basilea Campagna non fa pagare questa imposta all'acquirente che abita stabilmente nell'immobile. Deselezionate se non è la vostra residenza principale.",
    primaryResidenceHintBaselStadt:
      "Basilea Città dimezza l'imposta se abitate personalmente nell'immobile per almeno 6 anni. Deselezionate se non è il vostro caso.",
    primaryResidenceHintSolothurn:
      "Soletta non preleva questa imposta sull'abitazione in cui vivete stabilmente. Occorre farne richiesta prima di firmare l'atto. Deselezionate se non è la vostra residenza principale.",
    notaryLabel: 'Notaio',
    notaryHint:
      "Il notaio redige l'atto di vendita e lo fa firmare. Importo calcolato secondo la tariffa ufficiale dei notai del cantone (IVA inclusa), per una vendita semplice. L'atto di garanzia per la banca, le spese e il lavoro preparatorio non sono inclusi: chiedete un preventivo. A Zurigo, Basilea Città, Basilea Campagna e Obvaldo è contata solo la vostra metà, perché acquirente e venditore vi dividono di norma questi costi. Uri e Zugo non pubblicano un importo fisso: la cifra è una stima, basata sulla tariffa dell'associazione dei notai a Uri e su un esempio per un immobile da 1 milione di franchi a Zugo.",
  },
  assumptions: {
    title: 'Ipotesi',
    hint: 'Valori proposti sulla base di fonti pubbliche. Modificateli per testare altri scenari.',
    horizonLabel: 'Durata del confronto',
    renterInvestments: "Investimenti dell'inquilino",
    suggestedValue: 'Valore proposto: {value} %.',
    privateEstimate: 'stima privata',
    source: 'fonte',
    resetTo: 'Tornare a {value} %',
    mortgageInterestLabel: 'Tasso ipotecario',
    mortgageInterestHint:
      "Il tasso d'interesse effettivo della vostra ipoteca, pagato ogni anno sull'importo preso in prestito.",
    homeGrowthLabel: 'Aumento dei prezzi delle abitazioni',
    homeGrowthHint: "Di quanto aumenta in media ogni anno il valore dell'abitazione.",
    homeGrowthNote:
      'I prezzi variano molto a seconda dei periodi e possono scendere per diversi anni di fila: testate un aumento più basso, o persino un calo, per uno scenario prudente.',
    rentGrowthLabel: 'Aumento degli affitti',
    rentGrowthHint: "Di quanto aumenta in media ogni anno l'affitto.",
    etfReturnLabel: 'Rendimento degli investimenti (ETF)',
    pillar2InterestLabel: 'Interesse del 2° pilastro',
    pillar2InterestHint:
      'Se restate in affitto, il denaro del 2° pilastro resta nella cassa pensione e rende almeno questo tasso.',
    maintenanceLabel: "Manutenzione dell'abitazione",
    maintenanceHint:
      "Riparazioni, ristrutturazioni, assicurazione dell'edificio… pagate ogni anno dal proprietario. Un immobile vecchio o da ristrutturare richiede spesso di più. L'inquilino non ha questi costi: sono compresi nell'affitto.",
    msciWorldLabel: 'MSCI World (azioni mondiali)',
    msciWorldHint:
      'Rendimento annuo medio storico dal 1994: indice MSCI World in franchi, dividendi reinvestiti, prima dei costi del fondo e delle imposte. MSCI lo pubblica a confronto nella scheda «MSCI World ex Switzerland (CHF)», riga «MSCI World». I singoli anni variano molto attorno a questa media.',
    sp500Label: 'S&P 500 (azioni statunitensi)',
    sp500Hint:
      'Rendimento annuo medio storico dal 1994, calcolato a partire dai corsi e dai dividendi dello S&P 500 pubblicati da Robert Shiller, convertiti in franchi al cambio della BNS. Dividendi lordi: un po’ più favorevole del MSCI World (netto). Solo imprese statunitensi, con il rischio del dollaro. I singoli anni variano molto attorno a questa media.',
  },
  comparison: {
    title: 'Affittare o comprare?',
    showResult: 'Vedi il risultato dettagliato',
    rentWins: "L'affitto resta più conveniente su {years} anni",
    rentWinsDetail: 'Dopo {years} anni, affittare e investire lascia circa {amount} in più.',
    buyWinsFromStart: "L'acquisto è più conveniente fin dall'inizio",
    buyWinsAfter: "L'acquisto diventa più conveniente dopo {years} anni",
    buyWinsDetail: 'Dopo {years} anni, comprare lascia circa {amount} in più.',
    unaffordableWarning:
      "Attenzione: con questi importi, la banca rifiuterebbe probabilmente di finanziare l'acquisto (vedi sotto).",
    monthlySavingsTitle: 'Investito ogni mese (1° anno)',
    savingsRent: 'Affittando',
    savingsBuy: 'Comprando',
    budgetTooLowWarning:
      "Il budget mensile non copre i costi dell'alloggio: la differenza viene prelevata dagli investimenti.",
    chartExplanation:
      "Patrimonio netto ogni anno. Comprare: valore dell'abitazione meno l'ipoteca, più gli investimenti. Affittare: investimenti e 2° pilastro. In entrambi i casi viene investito ciò che resta del budget mensile dopo i costi dell'alloggio. Budget costante, stima senza imposte. Ipotesi modificabili.",
    calculationError: 'Calcolo impossibile: verificate gli importi e i tassi inseriti.',
    parametersError: 'Impossibile caricare i parametri del cantone.',
  },
  chart: {
    ariaLabel: 'Patrimonio nel corso degli anni',
    buy: 'Comprare',
    rent: 'Affittare e investire',
    years: 'Anni',
    yearTooltip: 'Anno {year}',
    seriesTooltip: '{series}: {amount}',
  },
  bank: {
    title: 'Cosa direbbe la banca',
    accepts: 'La banca dovrebbe accettare',
    refuses: 'La banca rifiuterebbe probabilmente',
    totalCosts: "Costi d'acquisto da pagare",
    mortgage: 'Importo preso in prestito',
    mortgageHint:
      "L'ipoteca: il prezzo meno ciò che resta dei vostri fondi propri una volta pagati i costi d'acquisto.",
    amortization: 'Rimborso obbligatorio',
    amortizationHint: 'Importo da rimborsare ogni anno durante i primi 15 anni (ammortamento).',
    annualCost: 'Costo annuo secondo la banca',
    annualCostHint:
      'Interessi al tasso di sicurezza + manutenzione + rimborso. È la cifra che la banca confronta con il vostro reddito, non ciò che pagherete realmente.',
    max: 'max.',
    min: 'min.',
    checkOwnFunds: 'I vostri fondi propri coprono il minimo e i costi',
    checkHardEquity: 'Fondi propri sufficienti al di fuori del 2° pilastro',
    checkIncomeRatio: 'Il costo annuo resta sostenibile',
  },
  rules: {
    title: 'Come decide la banca',
    officialSource: 'fonte ufficiale',
    minOwnFundsTitle: 'Fondi propri minimi',
    minOwnFundsText:
      "Apportate almeno il {rate} del prezzo con il vostro denaro, più tutti i costi d'acquisto.",
    hardEquityTitle: 'Fondi propri al di fuori del 2° pilastro',
    hardEquityText:
      'Almeno il {rate} del prezzo deve provenire dai vostri risparmi, non dalla cassa pensione.',
    notionalRateTitle: 'Tasso di sicurezza',
    notionalRateText:
      'Anche se i tassi attuali sono più bassi, la banca verifica che possiate pagare con un tasso del {rate}, nel caso in cui risalissero.',
    maxIncomeRatioTitle: 'Quota massima del reddito',
    maxIncomeRatioText:
      'Il costo annuo calcolato dalla banca (interessi al tasso di sicurezza, manutenzione e rimborso) non deve superare il {rate} del vostro reddito lordo.',
    amortizationTitle: 'Rimborso obbligatorio',
    amortizationValue: '{years} anni',
    amortizationText:
      'In {years} anni, rimborsate il prestito finché non supera più {fraction} del prezzo. Il resto può restare in prestito senza limiti di tempo.',
    twoThirds: 'due terzi (2/3)',
    half: 'la metà',
  },
  disclaimer:
    'Stima indicativa basata sulle regole ufficiali citate, senza valore di consulenza finanziaria. Ogni banca applica i propri criteri.',
  invest: {
    title: 'Perché investire, che siate in affitto o proprietari',
    lead: "Affittare o acquistare non decide tutto. Su 20 o 30 anni, cosa fate del denaro che resta conta quanto la scelta dell'abitazione.",
    cashTitle: 'Il denaro fermo perde valore',
    cashBody:
      "Su un conto di risparmio il vostro denaro rende poco. Con l'inflazione, ciò che permette di acquistare diminuisce di anno in anno, anche se il saldo resta lo stesso.",
    compoundTitle: "L'interesse composto fa la maggior parte del lavoro",
    compoundBody:
      "I guadagni di un anno rendono a loro volta l'anno successivo. All'inizio l'effetto è piccolo; dopo 15 o 20 anni i guadagni possono superare quanto avete versato. Il tempo conta spesso più dell'importo iniziale.",
    rentOrBuyTitle: 'Inquilini o proprietari: investire in entrambi i casi',
    rentOrBuyBody:
      "Chi affitta investe i fondi propri che non ha messo in un'abitazione e ciò che resta del budget. Chi acquista investe ciò che resta dopo interessi, manutenzione e ammortamento. Nel calcolatore è spesso questo risparmio investito a fare la differenza.",
    backToCalculator: 'Confrontare affitto e acquisto →',
    simulatorTitle: 'Simulate il vostro risparmio',
    initialLabel: 'Importo iniziale',
    monthlyLabel: 'Versamento mensile',
    yearsLabel: 'Durata',
    indexLabel: 'Investito in',
    returnLabel: 'Rendimento annuo medio',
    rateSource: 'Fonte del rendimento',
    resultTitle: 'Dopo {years} anni',
    resultTitleOne: 'Dopo 1 anno',
    resultGain: 'Differenza rispetto ai contanti: {amount}',
    chartAriaLabel: 'Risparmio investito e tenuto in contanti nel corso degli anni',
    chartInvested: 'Investito',
    chartCash: 'Tenuto in contanti',
    explanation:
      "Investito: il capitale cresce ogni anno al rendimento scelto, poi si aggiungono i versamenti dell'anno. Tenuto in contanti: la somma dei versamenti, senza interessi. Stima senza inflazione, costi né imposte.",
    disclaimer:
      'Queste cifre sono stime basate su rendimenti passati, che non garantiscono rendimenti futuri. Le azioni possono perdere valore, soprattutto su periodi brevi. Questa pagina spiega dei principi e non costituisce una consulenza in investimenti.',
    returnOutOfRange: "Il rendimento deve essere compreso tra {min} e {max} % all'anno.",
    error: 'Calcolo impossibile: verificate gli importi inseriti.',
  },
};
