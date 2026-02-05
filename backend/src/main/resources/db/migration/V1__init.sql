CREATE TABLE regions (
    id UUID PRIMARY KEY,
    name TEXT NOT NULL,
    latitude NUMERIC(9, 6) NOT NULL,
    longitude NUMERIC(9, 6) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE daily_weather (
    id UUID PRIMARY KEY,
    region_id UUID NOT NULL REFERENCES regions(id),
    weather_date DATE NOT NULL,
    temp_min NUMERIC(5, 2),
    temp_max NUMERIC(5, 2),
    temp_avg NUMERIC(5, 2),
    humidity NUMERIC(5, 2),
    wind_speed NUMERIC(6, 2),
    precipitation NUMERIC(6, 2),
    weather_summary TEXT,
    source TEXT NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    CONSTRAINT uq_region_date UNIQUE (region_id, weather_date)
);

CREATE INDEX idx_daily_weather_region_date ON daily_weather (region_id, weather_date);
