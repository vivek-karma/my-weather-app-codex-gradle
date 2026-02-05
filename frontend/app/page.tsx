"use client";

import { useEffect, useState } from "react";
import { createRegion, fetchRegions, fetchWeather, DailyWeather, Region } from "../lib/api";

const initialForm = { name: "", latitude: "", longitude: "" };

export default function HomePage() {
  const [regions, setRegions] = useState<Region[]>([]);
  const [form, setForm] = useState(initialForm);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [selectedRegionId, setSelectedRegionId] = useState<string>("");
  const [weatherDate, setWeatherDate] = useState("");
  const [weather, setWeather] = useState<DailyWeather[]>([]);
  const [weatherLoading, setWeatherLoading] = useState(false);
  const [weatherError, setWeatherError] = useState<string | null>(null);

  const loadRegions = async () => {
    setError(null);
    try {
      const data = await fetchRegions();
      setRegions(data);
      if (!selectedRegionId && data.length > 0) {
        setSelectedRegionId(data[0].id);
      }
    } catch (err) {
      setError(err instanceof Error ? err.message : "Unexpected error");
    }
  };

  useEffect(() => {
    loadRegions();
  }, []);

  useEffect(() => {
    if (!selectedRegionId) {
      setWeather([]);
      return;
    }
    void loadWeather();
  }, [selectedRegionId]);

  const loadWeather = async () => {
    if (!selectedRegionId) {
      return;
    }
    setWeatherLoading(true);
    setWeatherError(null);
    try {
      const data = await fetchWeather(selectedRegionId, weatherDate || undefined);
      setWeather(data);
    } catch (err) {
      setWeatherError(err instanceof Error ? err.message : "Unexpected error");
    } finally {
      setWeatherLoading(false);
    }
  };

  const onSubmit = async (event: React.FormEvent) => {
    event.preventDefault();
    setLoading(true);
    setError(null);

    try {
      await createRegion({
        name: form.name,
        latitude: Number(form.latitude),
        longitude: Number(form.longitude)
      });
      setForm(initialForm);
      await loadRegions();
    } catch (err) {
      setError(err instanceof Error ? err.message : "Unexpected error");
    } finally {
      setLoading(false);
    }
  };

  return (
    <main>
      <header>
        <h1>Weather Vault</h1>
        <p>Track daily regional weather. Start by adding your first region.</p>
      </header>

      <section className="grid two">
        <div className="card">
          <h2>Add Region</h2>
          <form className="grid" onSubmit={onSubmit}>
            <div className="grid">
              <label>
                Region name
                <input
                  value={form.name}
                  onChange={(event) => setForm({ ...form, name: event.target.value })}
                  placeholder="Bengaluru"
                  required
                />
              </label>
            </div>
            <div className="grid two">
              <label>
                Latitude
                <input
                  value={form.latitude}
                  onChange={(event) => setForm({ ...form, latitude: event.target.value })}
                  placeholder="12.9716"
                  required
                />
              </label>
              <label>
                Longitude
                <input
                  value={form.longitude}
                  onChange={(event) => setForm({ ...form, longitude: event.target.value })}
                  placeholder="77.5946"
                  required
                />
              </label>
            </div>
            <button type="submit" disabled={loading}>
              {loading ? "Saving..." : "Save region"}
            </button>
          </form>
          {error ? <p>{error}</p> : null}
        </div>

        <div className="card">
          <h2>Regions</h2>
          <ul>
            {regions.map((region) => (
              <li key={region.id}>
                <div>
                  <strong>{region.name}</strong>
                  <div>
                    <small>
                      {region.latitude}, {region.longitude}
                    </small>
                  </div>
                </div>
                <small>{new Date(region.createdAt).toLocaleDateString()}</small>
              </li>
            ))}
          </ul>
        </div>
      </section>

      <section className="card" style={{ marginTop: 24 }}>
        <h2>Daily Weather</h2>
        <div className="grid two" style={{ alignItems: "end" }}>
          <label>
            Region
            <select
              value={selectedRegionId}
              onChange={(event) => setSelectedRegionId(event.target.value)}
              disabled={regions.length === 0}
            >
              {regions.map((region) => (
                <option key={region.id} value={region.id}>
                  {region.name}
                </option>
              ))}
            </select>
          </label>
          <label>
            Date (optional)
            <input
              type="date"
              value={weatherDate}
              onChange={(event) => setWeatherDate(event.target.value)}
            />
          </label>
          <button type="button" onClick={loadWeather} disabled={weatherLoading || !selectedRegionId}>
            {weatherLoading ? "Loading..." : "Load weather"}
          </button>
        </div>
        {weatherError ? <p>{weatherError}</p> : null}
        <ul style={{ marginTop: 16 }}>
          {weather.map((entry) => (
            <li key={entry.id}>
              <div>
                <strong>{entry.date}</strong>
                <div>
                  <small>
                    {entry.weatherSummary ?? "N/A"} • {entry.source}
                  </small>
                </div>
              </div>
              <small>
                {entry.tempMin ?? "--"}° / {entry.tempMax ?? "--"}° (avg {entry.tempAvg ?? "--"}°)
              </small>
            </li>
          ))}
        </ul>
        {weather.length === 0 && !weatherLoading ? <p>No weather data yet.</p> : null}
      </section>
    </main>
  );
}
