export const NOTARY_FEE_CODE = 'NOTARY_FEE';

export interface CostFactorDefinition {
  code: string;
  label: string;
  hint: string;
  basis: string;
}

export const COST_FACTOR_DEFINITIONS: CostFactorDefinition[] = [
  {
    code: 'TRANSFER_TAX_CANTONAL_RATE',
    label: "Impôt sur l'achat – canton",
    hint: 'Taxe payée une seule fois au canton quand un bien change de propriétaire (appelée « droit de mutation »).',
    basis: 'du prix',
  },
  {
    code: 'TRANSFER_TAX_COMMUNAL_RATE',
    label: "Impôt sur l'achat – commune",
    hint: "Part du même impôt qui revient à la commune. Chaque commune fixe son taux, au maximum la moitié de l'impôt cantonal. Le taux affiché est ce maximum, appliqué par presque toutes les communes vaudoises.",
    basis: 'du prix',
  },
  {
    code: 'LAND_REGISTRY_FEE_RATE',
    label: 'Inscription comme propriétaire',
    hint: 'Frais officiels pour inscrire votre nom au registre foncier, le registre public qui indique à qui appartient chaque bien.',
    basis: 'du prix',
  },
  {
    code: 'MORTGAGE_NOTE_FEE_RATE',
    label: 'Garantie pour la banque',
    hint: 'Frais pour créer la « cédule hypothécaire », le document qui donne le logement en garantie à la banque. Souvent inutile si vous reprenez celle du vendeur : décochez alors.',
    basis: 'du montant emprunté',
  },
  {
    code: NOTARY_FEE_CODE,
    label: 'Notaire',
    hint: "Le notaire rédige et fait signer l'acte de vente. Montant calculé selon le tarif officiel des notaires vaudois (TVA comprise), pour une vente simple. Les débours et le travail de préparation ne sont pas inclus : demandez un devis.",
    basis: 'tarif officiel vaudois',
  },
];

export const CHECK_LABELS: Record<string, string> = {
  OWN_FUNDS: 'Votre apport couvre le minimum et les frais',
  HARD_EQUITY: 'Assez d’apport hors 2e pilier',
  INCOME_RATIO: 'Le coût annuel reste supportable',
};

export interface AssumptionDefinition {
  code: string;
  field: 'mortgageInterestRate' | 'homeGrowthRate' | 'rentGrowthRate' | 'etfReturnRate' | 'pillar2InterestRate' | 'maintenanceRate';
  label: string;
  hint: string;
  note?: string;
  min: number;
  max: number;
}

export const ASSUMPTION_DEFINITIONS: AssumptionDefinition[] = [
  {
    code: 'MORTGAGE_INTEREST_RATE',
    field: 'mortgageInterestRate',
    label: 'Taux hypothécaire',
    hint: "Le taux d'intérêt réel de votre hypothèque, payé chaque année sur le montant emprunté.",
    min: 0,
    max: 6,
  },
  {
    code: 'HOME_PRICE_GROWTH_RATE',
    field: 'homeGrowthRate',
    label: 'Hausse des prix des logements',
    hint: 'De combien la valeur du logement augmente en moyenne chaque année.',
    note: 'Les prix varient fortement selon les périodes et peuvent baisser plusieurs années de suite : testez une hausse plus faible, voire une baisse, pour un scénario prudent.',
    min: -3,
    max: 8,
  },
  {
    code: 'RENT_GROWTH_RATE',
    field: 'rentGrowthRate',
    label: 'Hausse des loyers',
    hint: 'De combien le loyer augmente en moyenne chaque année.',
    min: -2,
    max: 6,
  },
  {
    code: 'ETF_RETURN_RATE',
    field: 'etfReturnRate',
    label: 'Rendement des placements (ETF)',
    hint: '',
    min: -2,
    max: 12,
  },
  {
    code: 'PILLAR2_INTEREST_RATE',
    field: 'pillar2InterestRate',
    label: 'Intérêt du 2e pilier',
    hint: "Si vous louez, l'argent du 2e pilier reste dans votre caisse de pension et rapporte au moins ce taux.",
    min: 0,
    max: 5,
  },
  {
    code: 'MAINTENANCE_RATE',
    field: 'maintenanceRate',
    label: 'Entretien du logement',
    hint: "Réparations, rénovations, assurance du bâtiment… payés chaque année par le propriétaire. Un bien ancien ou à rénover demande souvent davantage. Le locataire n'a pas ces frais : ils sont compris dans le loyer.",
    min: 0,
    max: 3,
  },
];

export interface EtfIndexOption {
  code: string;
  label: string;
  hint: string;
}

export const ETF_INDEX_OPTIONS: EtfIndexOption[] = [
  {
    code: 'ETF_RETURN_RATE',
    label: 'MSCI World (actions mondiales)',
    hint: "Rendement annuel moyen historique depuis 1994 : indice MSCI World en francs, dividendes réinvestis, avant frais du fonds et impôts. MSCI le publie en comparaison sur la fiche « MSCI World ex Switzerland (CHF) », ligne « MSCI World ». Les années réelles varient fortement autour de cette moyenne.",
  },
  {
    code: 'SP500_RETURN_RATE',
    label: 'S&P 500 (actions américaines)',
    hint: "Rendement annuel moyen historique depuis 1994, calculé à partir des cours et dividendes du S&P 500 publiés par Robert Shiller, convertis en francs au cours de la BNS. Dividendes bruts : un peu plus favorable que le MSCI World (net). Uniquement des entreprises américaines, avec le risque du dollar. Les années réelles varient fortement autour de cette moyenne.",
  },
];
