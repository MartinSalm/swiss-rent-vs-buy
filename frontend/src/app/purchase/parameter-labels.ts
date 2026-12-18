import { TranslationKey } from '../i18n/translations';
import { AffordabilityCheck } from './purchase-api';

export const DEFAULT_CANTON_CODE = 'VD';

export const CANTON_LABELS: Record<string, TranslationKey> = {
  AG: 'cantons.aargau',
  AI: 'cantons.appenzellInnerrhoden',
  AR: 'cantons.appenzellAusserrhoden',
  BE: 'cantons.bern',
  BL: 'cantons.baselLandschaft',
  BS: 'cantons.baselStadt',
  FR: 'cantons.fribourg',
  GE: 'cantons.geneva',
  GL: 'cantons.glarus',
  GR: 'cantons.graubuenden',
  JU: 'cantons.jura',
  LU: 'cantons.lucerne',
  NE: 'cantons.neuchatel',
  NW: 'cantons.nidwalden',
  OW: 'cantons.obwalden',
  SG: 'cantons.stGallen',
  SH: 'cantons.schaffhausen',
  SO: 'cantons.solothurn',
  SZ: 'cantons.schwyz',
  TG: 'cantons.thurgau',
  TI: 'cantons.ticino',
  UR: 'cantons.uri',
  VD: 'cantons.vaud',
  VS: 'cantons.valais',
  ZG: 'cantons.zug',
  ZH: 'cantons.zurich',
};

export const NOTARY_FEE_CODE = 'NOTARY_FEE';
export const PRIMARY_RESIDENCE_RELIEF_CODE = 'PRIMARY_RESIDENCE_RELIEF';

export const PRIMARY_RESIDENCE_RELIEF_HINTS: Record<string, TranslationKey> = {
  BE: 'costs.primaryResidenceHintBern',
  BL: 'costs.primaryResidenceHintBaselLandschaft',
  BS: 'costs.primaryResidenceHintBaselStadt',
  FR: 'costs.primaryResidenceHintFribourg',
  GE: 'costs.primaryResidenceHintGeneva',
  NE: 'costs.primaryResidenceHintNeuchatel',
  SO: 'costs.primaryResidenceHintSolothurn',
};

export const ESTIMATED_FEE_CODES: Record<string, string[]> = {
  SZ: ['LAND_REGISTRY_FEE'],
  UR: [NOTARY_FEE_CODE],
  ZG: ['LAND_REGISTRY_FEE', NOTARY_FEE_CODE],
};

export interface CostFactorDefinition {
  code: string;
  label: TranslationKey;
  hint: TranslationKey;
  basis: TranslationKey;
}

export const COST_FACTOR_DEFINITIONS: CostFactorDefinition[] = [
  {
    code: 'TRANSFER_TAX_CANTONAL_RATE',
    label: 'costs.transferTaxCantonalLabel',
    hint: 'costs.transferTaxCantonalHint',
    basis: 'costs.basisPrice',
  },
  {
    code: 'TRANSFER_TAX_CANTONAL',
    label: 'costs.transferTaxCantonalLabel',
    hint: 'costs.transferTaxCantonalHint',
    basis: 'costs.basisOfficialTariff',
  },
  {
    code: 'TRANSFER_TAX_COMMUNAL_RATE',
    label: 'costs.transferTaxCommunalLabel',
    hint: 'costs.transferTaxCommunalHint',
    basis: 'costs.basisPrice',
  },
  {
    code: 'TRANSFER_TAX_COMMUNAL_SHARE',
    label: 'costs.transferTaxCommunalLabel',
    hint: 'costs.transferTaxCommunalHint',
    basis: 'costs.basisCantonalTax',
  },
  {
    code: 'LAND_REGISTRY_FEE_RATE',
    label: 'costs.landRegistryLabel',
    hint: 'costs.landRegistryHint',
    basis: 'costs.basisPrice',
  },
  {
    code: 'LAND_REGISTRY_FEE',
    label: 'costs.landRegistryLabel',
    hint: 'costs.landRegistryHint',
    basis: 'costs.basisOfficialTariff',
  },
  {
    code: 'MORTGAGE_NOTE_FEE_RATE',
    label: 'costs.mortgageNoteLabel',
    hint: 'costs.mortgageNoteHint',
    basis: 'costs.basisMortgage',
  },
  {
    code: 'MORTGAGE_REGISTRATION_TAX_RATE',
    label: 'costs.mortgageTaxLabel',
    hint: 'costs.mortgageTaxHint',
    basis: 'costs.basisMortgage',
  },
  {
    code: PRIMARY_RESIDENCE_RELIEF_CODE,
    label: 'costs.primaryResidenceLabel',
    hint: 'costs.primaryResidenceHintGeneva',
    basis: 'costs.basisCantonRules',
  },
  {
    code: NOTARY_FEE_CODE,
    label: 'costs.notaryLabel',
    hint: 'costs.notaryHint',
    basis: 'costs.basisOfficialTariff',
  },
];

export const CHECK_LABELS: Record<AffordabilityCheck['code'], TranslationKey> = {
  OWN_FUNDS: 'bank.checkOwnFunds',
  HARD_EQUITY: 'bank.checkHardEquity',
  INCOME_RATIO: 'bank.checkIncomeRatio',
};

export interface AssumptionDefinition {
  code: string;
  field:
    | 'mortgageInterestRate'
    | 'homeGrowthRate'
    | 'rentGrowthRate'
    | 'etfReturnRate'
    | 'pillar2InterestRate'
    | 'maintenanceRate';
  label: TranslationKey;
  hint?: TranslationKey;
  note?: TranslationKey;
  min: number;
  max: number;
}

export const ASSUMPTION_DEFINITIONS: AssumptionDefinition[] = [
  {
    code: 'MORTGAGE_INTEREST_RATE',
    field: 'mortgageInterestRate',
    label: 'assumptions.mortgageInterestLabel',
    hint: 'assumptions.mortgageInterestHint',
    min: 0,
    max: 6,
  },
  {
    code: 'HOME_PRICE_GROWTH_RATE',
    field: 'homeGrowthRate',
    label: 'assumptions.homeGrowthLabel',
    hint: 'assumptions.homeGrowthHint',
    note: 'assumptions.homeGrowthNote',
    min: -3,
    max: 8,
  },
  {
    code: 'RENT_GROWTH_RATE',
    field: 'rentGrowthRate',
    label: 'assumptions.rentGrowthLabel',
    hint: 'assumptions.rentGrowthHint',
    min: -2,
    max: 6,
  },
  {
    code: 'ETF_RETURN_RATE',
    field: 'etfReturnRate',
    label: 'assumptions.etfReturnLabel',
    min: -2,
    max: 12,
  },
  {
    code: 'PILLAR2_INTEREST_RATE',
    field: 'pillar2InterestRate',
    label: 'assumptions.pillar2InterestLabel',
    hint: 'assumptions.pillar2InterestHint',
    min: 0,
    max: 5,
  },
  {
    code: 'MAINTENANCE_RATE',
    field: 'maintenanceRate',
    label: 'assumptions.maintenanceLabel',
    hint: 'assumptions.maintenanceHint',
    min: 0,
    max: 3,
  },
];

export interface EtfIndexOption {
  code: string;
  label: TranslationKey;
  hint: TranslationKey;
}

export const ETF_INDEX_OPTIONS: EtfIndexOption[] = [
  {
    code: 'ETF_RETURN_RATE',
    label: 'assumptions.msciWorldLabel',
    hint: 'assumptions.msciWorldHint',
  },
  {
    code: 'SP500_RETURN_RATE',
    label: 'assumptions.sp500Label',
    hint: 'assumptions.sp500Hint',
  },
];
