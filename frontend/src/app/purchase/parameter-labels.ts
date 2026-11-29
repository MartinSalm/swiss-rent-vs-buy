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
