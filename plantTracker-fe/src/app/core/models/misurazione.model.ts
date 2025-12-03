export interface Pianta {
  id: number;
  nome?: string;
  tipo?: string;
}

export interface Misurazione {
  id: number;
  pianta: Pianta;
  dataMisurazione: string;
  temperatura: number;
  umidita: number;
  luminosita: number;
}

export interface ChartData {
  labels: string[];
  datasets: Dataset[];
}

export interface Dataset {
  label: string;
  data: number[];
  backgroundColor?: string | string[];
  borderColor?: string | string[];
  borderWidth?: number;
  tension?: number;
  fill?: boolean;
}