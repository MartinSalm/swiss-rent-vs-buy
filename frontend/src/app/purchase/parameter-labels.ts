import { BankRules } from './purchase-api';

export interface CostFactorDefinition {
  code: string;
  label: string;
  basis: string;
}

export interface BankRuleDefinition {
  code: string;
  field: keyof BankRules;
  label: string;
  unit: 'percent' | 'years';
}

export const COST_FACTOR_DEFINITIONS: CostFactorDefinition[] = [
  { code: 'TRANSFER_TAX_CANTONAL_RATE', label: 'Droit de mutation cantonal', basis: 'du prix' },
  { code: 'TRANSFER_TAX_COMMUNAL_RATE', label: 'Droit de mutation communal', basis: 'du prix' },
  { code: 'LAND_REGISTRY_FEE_RATE', label: 'Émolument du registre foncier', basis: 'du prix' },
  {
    code: 'MORTGAGE_NOTE_FEE_RATE',
    label: 'Inscription de la cédule hypothécaire',
    basis: "de l'hypothèque",
  },
  { code: 'NOTARY_FEE_RATE', label: 'Frais de notaire', basis: 'du prix' },
];

export const BANK_RULE_DEFINITIONS: BankRuleDefinition[] = [
  {
    code: 'MIN_OWN_FUNDS_RATE',
    field: 'minOwnFundsRate',
    label: 'Fonds propres minimaux',
    unit: 'percent',
  },
  {
    code: 'MIN_HARD_EQUITY_RATE',
    field: 'minHardEquityRate',
    label: 'Fonds propres hors 2e pilier',
    unit: 'percent',
  },
  {
    code: 'NOTIONAL_INTEREST_RATE',
    field: 'notionalInterestRate',
    label: 'Taux théorique',
    unit: 'percent',
  },
  {
    code: 'MAINTENANCE_RATE',
    field: 'maintenanceRate',
    label: "Frais d'entretien annuels",
    unit: 'percent',
  },
  {
    code: 'MAX_INCOME_RATIO',
    field: 'maxIncomeRatio',
    label: 'Part maximale du revenu',
    unit: 'percent',
  },
  {
    code: 'AMORTIZATION_TARGET_LTV',
    field: 'amortizationTargetLtv',
    label: "Objectif d'amortissement",
    unit: 'percent',
  },
  {
    code: 'AMORTIZATION_YEARS',
    field: 'amortizationYears',
    label: "Durée d'amortissement",
    unit: 'years',
  },
];

export const CHECK_LABELS: Record<string, string> = {
  OWN_FUNDS: "Fonds propres (minimum + frais d'achat)",
  HARD_EQUITY: 'Fonds propres hors 2e pilier',
  INCOME_RATIO: 'Charges théoriques / revenu brut',
};
