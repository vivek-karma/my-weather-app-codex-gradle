export type Region = {
  id: string;
  name: string;
  latitude: number;
  longitude: number;
  createdAt: string;
};

export type DailyWeather = {
  id: string;
  regionId: string;
  date: string;
  tempMin: number | null;
  tempMax: number | null;
  tempAvg: number | null;
  humidity: number | null;
  windSpeed: number | null;
  precipitation: number | null;
  weatherSummary: string | null;
  source: string;
  createdAt: string;
};

const baseUrl = process.env.NEXT_PUBLIC_API_BASE ?? "http://localhost:8080";

export async function fetchRegions(): Promise<Region[]> {
  const res = await fetch(`${baseUrl}/regions`, { cache: "no-store" });
  if (!res.ok) {
    throw new Error("Failed to load regions");
  }
  return res.json();
}

export async function createRegion(payload: {
  name: string;
  latitude: number;
  longitude: number;
}): Promise<Region> {
  const res = await fetch(`${baseUrl}/regions`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(payload)
  });

  if (!res.ok) {
    throw new Error("Failed to create region");
  }

  return res.json();
}

export async function fetchWeather(regionId: string, date?: string): Promise<DailyWeather[]> {
  const params = new URLSearchParams({ regionId });
  if (date) {
    params.set("date", date);
  }

  const res = await fetch(`${baseUrl}/weather?${params.toString()}`, { cache: "no-store" });
  if (!res.ok) {
    throw new Error("Failed to load weather");
  }
  return res.json();
}
