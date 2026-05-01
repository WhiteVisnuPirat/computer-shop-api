CREATE INDEX IF NOT EXISTS idx_desktop_form_factor ON desktop_computers(form_factor);
CREATE INDEX IF NOT EXISTS idx_laptop_size ON laptops(size);
CREATE INDEX IF NOT EXISTS idx_monitor_diagonal ON monitors(diagonal);
CREATE INDEX IF NOT EXISTS idx_hard_drive_capacity ON hard_drives(capacity);