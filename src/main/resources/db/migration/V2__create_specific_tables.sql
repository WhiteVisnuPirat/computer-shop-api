CREATE TABLE IF NOT EXISTS desktop_computers (
                                                 product_id BIGINT PRIMARY KEY REFERENCES products(id) ON DELETE CASCADE,
    form_factor VARCHAR(20) NOT NULL
    );

CREATE TABLE IF NOT EXISTS laptops (
                                       product_id BIGINT PRIMARY KEY REFERENCES products(id) ON DELETE CASCADE,
    size VARCHAR(10) NOT NULL
    );

CREATE TABLE IF NOT EXISTS monitors (
                                        product_id BIGINT PRIMARY KEY REFERENCES products(id) ON DELETE CASCADE,
    diagonal INTEGER NOT NULL
    );

CREATE TABLE IF NOT EXISTS hard_drives (
                                           product_id BIGINT PRIMARY KEY REFERENCES products(id) ON DELETE CASCADE,
    capacity INTEGER NOT NULL
    );