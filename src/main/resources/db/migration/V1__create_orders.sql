CREATE TABLE orders (
    id UUID PRIMARY KEY,
    product_code TEXT NOT NULL,
    quantity INTEGER NOT NULL,
    unit_price NUMERIC(12, 2) NOT NULL,
    status TEXT NOT NULL DEFAULT 'CREATED',
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT orders_product_code_nonblank CHECK (btrim(product_code) <> ''),
    CONSTRAINT orders_quantity_positive CHECK (quantity > 0),
    CONSTRAINT orders_unit_price_valid CHECK (unit_price >= 0 AND unit_price <> 'NaN'::numeric),
    CONSTRAINT orders_status_nonblank CHECK (btrim(status) <> '')
);
