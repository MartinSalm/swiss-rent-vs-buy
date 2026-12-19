export const fr = {
  meta: {
    calculator: {
      title: 'Louer ou acheter en Suisse ? Calculateur gratuit',
      description:
        "Faut-il louer ou acheter son logement en Suisse ? Comparez sur la durée : frais d'achat des 26 cantons, hypothèque, règles des banques et placement en ETF.",
    },
    invest: {
      title: 'Pourquoi investir, locataire ou propriétaire ?',
      description:
        "Locataire ou propriétaire en Suisse, ce que vous faites de votre épargne compte autant que le logement. Simulez l'effet des intérêts composés.",
    },
  },
  header: {
    eyebrow: 'Suisse',
    title: 'Louer ou acheter ?',
    lead: "Comparez ce que devient votre argent si vous restez locataire et placez votre épargne, ou si vous achetez un logement. Frais d'achat et règles des banques suisses inclus.",
  },
  nav: {
    calculator: 'Calculateur',
    invest: 'Pourquoi investir ?',
  },
  language: {
    label: 'Langue',
  },
  theme: {
    toLight: 'Passer en mode clair',
    toDark: 'Passer en mode sombre',
    light: '☀ Mode clair',
    dark: '☾ Mode sombre',
  },
  status: {
    server: 'Serveur : {status}',
    checking: 'vérification…',
    up: 'disponible',
    down: 'indisponible',
  },
  footer: {
    photoCredit: 'Photo : {author} / Unsplash',
  },
  sections: {
    prefilled: 'Prérempli',
  },
  units: {
    perYear: '/ an',
    years: 'ans',
    percentPerYear: '% par an',
  },
  situation: {
    title: 'Votre situation',
    ownFundsLabel: 'Votre épargne disponible (fonds propres)',
    ownFundsHint:
      "L'argent que vous mettriez dans l'achat : épargne, titres, donation, 3e pilier… Si vous restez locataire, c'est cet argent qui est placé.",
    incomeLabel: 'Revenu brut annuel du ménage',
    incomeHint:
      'Le total des salaires avant impôts et charges sociales, par an, de toutes les personnes qui achètent.',
    pillar2Toggle: "J'utilise une partie de mon 2e pilier (caisse de pension)",
    pillar2Hint:
      "Vous pouvez retirer de l'argent de votre caisse de pension pour acheter votre logement principal, mais une partie de l'apport doit venir d'autres économies.",
    pillar2Label: 'Dont 2e pilier',
    rentLabel: "Loyer mensuel d'un logement comparable",
    rentHint:
      "Le loyer d'un logement semblable à celui que vous achèteriez (même taille, même région). Si le logement acheté ressemble au vôtre, indiquez votre loyer actuel.",
    budgetLabel: "Budget mensuel pour le logement et l'épargne",
    budgetHint:
      "Ce que votre ménage peut consacrer chaque mois au logement et à l'épargne, après impôts et dépenses courantes. Le même budget sert aux deux scénarios : ce qui reste après le loyer ou les frais de propriétaire est placé.",
  },
  cantons: {
    aargau: 'Argovie',
    appenzellAusserrhoden: 'Appenzell Rhodes-Extérieures',
    appenzellInnerrhoden: 'Appenzell Rhodes-Intérieures',
    baselLandschaft: 'Bâle-Campagne',
    baselStadt: 'Bâle-Ville',
    bern: 'Berne',
    fribourg: 'Fribourg',
    geneva: 'Genève',
    glarus: 'Glaris',
    graubuenden: 'Grisons',
    jura: 'Jura',
    lucerne: 'Lucerne',
    neuchatel: 'Neuchâtel',
    nidwalden: 'Nidwald',
    obwalden: 'Obwald',
    schaffhausen: 'Schaffhouse',
    schwyz: 'Schwytz',
    solothurn: 'Soleure',
    stGallen: 'Saint-Gall',
    thurgau: 'Thurgovie',
    ticino: 'Tessin',
    uri: 'Uri',
    valais: 'Valais',
    vaud: 'Vaud',
    zug: 'Zoug',
    zurich: 'Zurich',
  },
  home: {
    title: 'Le logement',
    cantonLabel: 'Canton',
    cantonAverage: 'Moyenne du canton ({canton})',
    priceLabel: 'Prix du logement',
    surfaceLabel: 'Surface habitable',
    surfacePlaceholder: 'ex. 100',
    estimate: 'Estimer le prix et le loyer',
    estimateWarning:
      "Estimation pour {place} : {pricePerM2} le m² à l'achat (prix médian des annonces), {rentPerM2} le m² par mois en location (loyer officiel d'un bail récent). Les prix varient fortement selon l'état du bien.",
    priceSource: 'source prix',
    rentSource: 'source loyer',
    rentEstimateNote:
      "Estimé d'après le prix, pour {place} : loyer officiel d'un bail récent ({rentPerM2} le m² par mois) pour {pricePerM2} le m² à l'achat (annonces). C'est une moyenne cantonale et les loyers varient beaucoup d'une ville à l'autre : adaptez-la à votre région. C'est le montant qui pèse le plus sur le résultat.",
    openSurfaceHelper: 'Je ne connais pas le prix : estimer à partir de la surface',
  },
  costs: {
    title: "Frais d'achat",
    hint: "Payés une seule fois, en plus du prix, avec votre apport : la banque ne les finance pas. Les taux officiels s'appliquent automatiquement. Décochez ce qui ne vous concerne pas.",
    source: 'source',
    quotePlaceholder: 'Montant du devis',
    quoteAriaLabel: 'Montant du devis du notaire en francs',
    officialTariff: 'Montant proposé',
    haveQuote: "J'ai un devis",
    basisPrice: 'du prix',
    basisMortgage: 'du montant emprunté',
    basisCantonalTax: "de l'impôt cantonal",
    basisCantonRules: 'selon les règles du canton',
    basisOfficialTariff: 'tarif officiel du canton',
    basisEstimate: 'estimation',
    basisPrimaryResidence: 'si prix ≤ {maxPrice}',
    transferTaxCantonalLabel: "Impôt sur l'achat – canton",
    transferTaxCantonalHint:
      'Taxe payée une seule fois au canton quand un bien change de propriétaire (appelée « droit de mutation »). À Bâle-Campagne et à Obwald, seule votre moitié est comptée, car le vendeur paie l’autre moitié.',
    transferTaxCommunalLabel: "Impôt sur l'achat – commune",
    transferTaxCommunalHint:
      "Part du même impôt qui revient à la commune. Chaque commune fixe son taux : celui affiché est le maximum autorisé par la loi cantonale. Certaines communes demandent moins, voire rien : décochez si c'est votre cas. En Appenzell Rhodes-Extérieures, seule votre moitié est comptée, car l'acheteur et le vendeur y partagent normalement cet impôt.",
    landRegistryLabel: 'Inscription comme propriétaire',
    landRegistryHint:
      "Frais officiels pour inscrire votre nom au registre foncier, le registre public qui indique à qui appartient chaque bien. À Zurich, Bâle-Ville, Obwald et Zoug, seule votre moitié est comptée, car l'acheteur et le vendeur y partagent normalement ces frais. À Schwytz et à Zoug, les frais dépendent du cas : c'est une estimation pour un logement à 1 million de francs.",
    mortgageNoteLabel: 'Garantie pour la banque',
    mortgageNoteHint:
      'Frais pour créer la « cédule hypothécaire », le document qui donne le logement en garantie à la banque. Souvent inutile si vous reprenez celle du vendeur : décochez alors.',
    mortgageTaxLabel: "Impôt sur l'hypothèque",
    mortgageTaxHint:
      "Taxe payée une seule fois au canton quand une nouvelle garantie est créée pour la banque (droit d'enregistrement). Souvent évitable si vous reprenez la cédule du vendeur : décochez alors.",
    primaryResidenceLabel: 'Réduction résidence principale',
    primaryResidenceHintFribourg:
      "Fribourg exonère une partie du prix si c'est votre premier logement, que vous l'habitez au moins 2 ans et que le prix ne dépasse pas un plafond. La réduction diminue par paliers, puis disparaît. Décochez si vous avez déjà été propriétaire ou si ce n'est pas votre résidence principale.",
    primaryResidenceHintNeuchatel:
      "Neuchâtel applique un taux réduit si vous habitez durablement le logement. Décochez si ce n'est pas votre résidence principale.",
    primaryResidenceHintGeneva:
      "Casatax : Genève réduit l'impôt sur l'achat et divise par deux l'impôt sur l'hypothèque si le prix ne dépasse pas le plafond et si vous habitez le logement au moins 3 ans. Décochez si ce n'est pas votre résidence principale.",
    primaryResidenceHintBern:
      "Berne ne taxe pas les 800 000 premiers francs du prix si le logement devient votre résidence principale et que vous l'habitez au moins 2 ans sans interruption. Il faut en faire la demande. Décochez si ce n'est pas votre résidence principale.",
    primaryResidenceHintBaselLandschaft:
      "Bâle-Campagne ne fait pas payer cet impôt à l'acheteur qui habite durablement le logement. Décochez si ce n'est pas votre résidence principale.",
    primaryResidenceHintBaselStadt:
      "Bâle-Ville divise l'impôt par deux si vous habitez vous-même le logement pendant au moins 6 ans. Décochez si ce n'est pas votre cas.",
    primaryResidenceHintSolothurn:
      "Soleure ne prélève pas cet impôt sur un logement que vous habitez durablement. Il faut en faire la demande avant de signer l'acte. Décochez si ce n'est pas votre résidence principale.",
    notaryLabel: 'Notaire',
    notaryHint:
      "Le notaire rédige et fait signer l'acte de vente. Montant calculé selon le tarif officiel des notaires du canton (TVA comprise), pour une vente simple. L'acte de garantie pour la banque, les débours et le travail de préparation ne sont pas inclus : demandez un devis. À Zurich, Bâle-Ville, Bâle-Campagne et Obwald, seule votre moitié est comptée, car l'acheteur et le vendeur y partagent normalement ces frais. Uri et Zoug ne publient pas de montant fixe : le chiffre est une estimation, d'après le tarif de l'association des notaires à Uri et un exemple pour un logement à 1 million de francs à Zoug.",
  },
  assumptions: {
    title: 'Hypothèses',
    hint: "Valeurs proposées à partir de sources publiques. Modifiez-les pour tester d'autres scénarios.",
    horizonLabel: 'Durée de la comparaison',
    renterInvestments: 'Placements du locataire',
    suggestedValue: 'Valeur proposée : {value} %.',
    privateEstimate: 'estimation privée',
    source: 'source',
    resetTo: 'Revenir à {value} %',
    mortgageInterestLabel: 'Taux hypothécaire',
    mortgageInterestHint:
      "Le taux d'intérêt réel de votre hypothèque, payé chaque année sur le montant emprunté.",
    homeGrowthLabel: 'Hausse des prix des logements',
    homeGrowthHint: 'De combien la valeur du logement augmente en moyenne chaque année.',
    homeGrowthNote:
      'Les prix varient fortement selon les périodes et peuvent baisser plusieurs années de suite : testez une hausse plus faible, voire une baisse, pour un scénario prudent.',
    rentGrowthLabel: 'Hausse des loyers',
    rentGrowthHint: 'De combien le loyer augmente en moyenne chaque année.',
    etfReturnLabel: 'Rendement des placements (ETF)',
    pillar2InterestLabel: 'Intérêt du 2e pilier',
    pillar2InterestHint:
      "Si vous louez, l'argent du 2e pilier reste dans votre caisse de pension et rapporte au moins ce taux.",
    maintenanceLabel: 'Entretien du logement',
    maintenanceHint:
      "Réparations, rénovations, assurance du bâtiment… payés chaque année par le propriétaire. Un bien ancien ou à rénover demande souvent davantage. Le locataire n'a pas ces frais : ils sont compris dans le loyer.",
    msciWorldLabel: 'MSCI World (actions mondiales)',
    msciWorldHint:
      'Rendement annuel moyen historique depuis 1994 : indice MSCI World en francs, dividendes réinvestis, avant frais du fonds et impôts. MSCI le publie en comparaison sur la fiche « MSCI World ex Switzerland (CHF) », ligne « MSCI World ». Les années réelles varient fortement autour de cette moyenne.',
    sp500Label: 'S&P 500 (actions américaines)',
    sp500Hint:
      'Rendement annuel moyen historique depuis 1994, calculé à partir des cours et dividendes du S&P 500 publiés par Robert Shiller, convertis en francs au cours de la BNS. Dividendes bruts : un peu plus favorable que le MSCI World (net). Uniquement des entreprises américaines, avec le risque du dollar. Les années réelles varient fortement autour de cette moyenne.',
  },
  comparison: {
    title: 'Louer ou acheter ?',
    showResult: 'Voir le résultat détaillé',
    rentWins: 'Louer reste plus avantageux sur {years} ans',
    rentWinsDetail: 'Après {years} ans, louer et placer laisse environ {amount} de plus.',
    buyWinsFromStart: 'Acheter est plus avantageux dès le départ',
    buyWinsAfter: 'Acheter devient plus avantageux après {years} ans',
    buyWinsDetail: 'Après {years} ans, acheter laisse environ {amount} de plus.',
    unaffordableWarning:
      "Attention : avec ces montants, la banque refuserait probablement de financer l'achat (voir ci-dessous).",
    monthlySavingsTitle: 'Placé chaque mois (1re année)',
    savingsRent: 'En louant',
    savingsBuy: 'En achetant',
    budgetTooLowWarning:
      'Le budget mensuel ne couvre pas les frais de logement : la différence est prélevée sur les placements.',
    chartExplanation:
      "Patrimoine net chaque année. Acheter : valeur du logement moins l'hypothèque, plus les placements. Louer : placements et 2e pilier. Dans les deux cas, ce qui reste du budget mensuel après les frais de logement est placé. Budget constant, estimation sans impôts. Hypothèses modifiables.",
    calculationError: 'Calcul impossible : vérifiez les montants et les taux saisis.',
    parametersError: 'Impossible de charger les paramètres du canton.',
  },
  chart: {
    ariaLabel: 'Patrimoine au fil des années',
    buy: 'Acheter',
    rent: 'Louer et placer',
    years: 'Années',
    yearTooltip: 'Année {year}',
    seriesTooltip: '{series} : {amount}',
  },
  bank: {
    title: 'Ce que dirait la banque',
    accepts: 'La banque devrait accepter',
    refuses: 'La banque refuserait probablement',
    totalCosts: "Frais d'achat à payer",
    mortgage: 'Montant emprunté',
    mortgageHint:
      "L'hypothèque : le prix moins ce qui reste de votre apport une fois les frais d'achat payés.",
    amortization: 'Remboursement obligatoire',
    amortizationHint:
      'Montant à rembourser chaque année pendant les 15 premières années (amortissement).',
    annualCost: 'Coût annuel selon la banque',
    annualCostHint:
      "Intérêts au taux de sécurité + entretien + remboursement. C'est le chiffre que la banque compare à votre revenu, pas ce que vous paierez réellement.",
    max: 'max.',
    min: 'min.',
    checkOwnFunds: 'Votre apport couvre le minimum et les frais',
    checkHardEquity: 'Assez d’apport hors 2e pilier',
    checkIncomeRatio: 'Le coût annuel reste supportable',
  },
  rules: {
    title: 'Comment la banque décide',
    officialSource: 'source officielle',
    minOwnFundsTitle: 'Apport minimum',
    minOwnFundsText:
      "Vous apportez au moins {rate} du prix avec votre propre argent, plus tous les frais d'achat.",
    hardEquityTitle: 'Apport hors 2e pilier',
    hardEquityText:
      'Au moins {rate} du prix doit venir de votre épargne, pas de votre caisse de pension.',
    notionalRateTitle: 'Taux de sécurité',
    notionalRateText:
      'Même si les taux actuels sont plus bas, la banque vérifie que vous pourriez payer avec un taux de {rate}, au cas où ils remonteraient.',
    maxIncomeRatioTitle: 'Part maximale du revenu',
    maxIncomeRatioText:
      'Le coût annuel calculé par la banque (intérêts au taux de sécurité, entretien et remboursement) ne doit pas dépasser {rate} de votre revenu brut.',
    amortizationTitle: 'Remboursement obligatoire',
    amortizationValue: '{years} ans',
    amortizationText:
      "En {years} ans, vous remboursez l'emprunt jusqu'à ce qu'il ne dépasse plus {fraction} du prix. Le reste peut rester emprunté sans limite de durée.",
    twoThirds: 'deux tiers (2/3)',
    half: 'la moitié',
  },
  disclaimer:
    'Estimation indicative basée sur les règles officielles citées, sans valeur de conseil financier. Chaque banque applique ses propres critères.',
  invest: {
    title: 'Pourquoi investir, que vous louiez ou achetiez',
    lead: "Louer ou acheter ne décide pas de tout. Sur 20 ou 30 ans, ce que vous faites de l'argent qui reste compte autant que le choix du logement.",
    cashTitle: "L'argent qui dort perd de la valeur",
    cashBody:
      "Sur un compte épargne, votre argent rapporte peu. Avec l'inflation, ce qu'il permet d'acheter diminue d'année en année, même si le montant affiché ne bouge pas.",
    compoundTitle: 'Les intérêts composés font le gros du travail',
    compoundBody:
      "Les gains d'une année rapportent à leur tour l'année suivante. Au début l'effet est faible ; après 15 ou 20 ans, les gains peuvent dépasser ce que vous avez versé. Le temps compte souvent plus que le montant de départ.",
    rentOrBuyTitle: 'Locataire ou propriétaire : investir dans les deux cas',
    rentOrBuyBody:
      "Le locataire place l'apport qu'il n'a pas mis dans un logement et ce qui reste de son budget. Le propriétaire place ce qui reste après les intérêts, l'entretien et l'amortissement. Dans le calculateur, c'est souvent cette épargne placée qui fait pencher la balance.",
    backToCalculator: 'Comparer louer et acheter →',
    simulatorTitle: 'Simulez votre épargne',
    initialLabel: 'Montant de départ',
    monthlyLabel: 'Versement mensuel',
    yearsLabel: 'Durée',
    indexLabel: 'Placé dans',
    returnLabel: 'Rendement annuel moyen',
    rateSource: 'Source du rendement',
    resultTitle: 'Après {years} ans',
    resultTitleOne: 'Après 1 an',
    resultGain: 'Écart avec le liquide : {amount}',
    chartAriaLabel: 'Épargne investie et gardée en liquide au fil des années',
    chartInvested: 'Investi',
    chartCash: 'Gardé en liquide',
    explanation:
      "Investi : le capital grandit chaque année au rendement choisi, puis les versements de l'année s'y ajoutent. Gardé en liquide : la somme des versements, sans intérêts. Estimation sans inflation, frais ni impôts.",
    disclaimer:
      'Ces chiffres sont des estimations basées sur des rendements passés, qui ne garantissent pas les rendements futurs. Les actions peuvent perdre de la valeur, surtout sur de courtes périodes. Cette page explique des principes et ne constitue pas un conseil en placement.',
    returnOutOfRange: 'Le rendement doit être compris entre {min} et {max} % par an.',
    error: 'Calcul impossible : vérifiez les montants saisis.',
  },
};
