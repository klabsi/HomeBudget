CREATE TABLE product_category (
    product_category_id SERIAL PRIMARY KEY,
    category_name VARCHAR NOT NULL
);

CREATE TABLE product (
    product_id SERIAL PRIMARY KEY,
    product_name VARCHAR NOT NULL,
    product_category_id INTEGER NOT NULL,
    CONSTRAINT fk_product_category FOREIGN KEY(product_category_id)
        REFERENCES product_category(product_category_id)
);

CREATE TABLE quantity (
    quantity_id SERIAL PRIMARY KEY,
    quantity_name VARCHAR NOT NULL
);

CREATE TABLE account_details (
    account_details_id SERIAL PRIMARY KEY,
    role VARCHAR NOT NULL
    );

CREATE TABLE user_credential (
    user_credential_id SERIAL PRIMARY KEY,
    username VARCHAR NOT NULL,
    password_hash VARCHAR NOT NULL,
    account_details_id INTEGER NOT NULL,
    CONSTRAINT fk_user_credential_details FOREIGN KEY(account_details_id)
        REFERENCES account_details(account_details_id)
);

CREATE TABLE person (
    person_id SERIAL PRIMARY KEY,
    first_name VARCHAR NOT NULL,
    user_credential_id INTEGER NOT NULL,
    CONSTRAINT fk_user_credential_person FOREIGN KEY(user_credential_id)
                REFERENCES user_credential(user_credential_id)
);

CREATE TABLE transactions (
    transaction_id SERIAL PRIMARY KEY,
    date_of_purchase DATE,
    person_id INTEGER NOT NULL,
    CONSTRAINT fk_transactions_person FOREIGN KEY(person_id)
        REFERENCES person(person_id)
);

CREATE TABLE price (
    price_id SERIAL PRIMARY KEY,
    product_id INTEGER NOT NULL,
    price DOUBLE PRECISION,
    transaction_id INTEGER NOT NULL,
    quantity_id INTEGER NOT NULL,
    CONSTRAINT fk_price_product FOREIGN KEY(product_id)
        REFERENCES product(product_id),
    CONSTRAINT fk_price_transaction FOREIGN KEY(transaction_id)
        REFERENCES transactions(transaction_id),
    CONSTRAINT fk_price_quantity FOREIGN KEY(quantity_id)
        REFERENCES quantity(quantity_id)
);

CREATE TABLE products_in_transaction (
    products_in_transaction_id SERIAL PRIMARY KEY,
    transaction_id INTEGER NOT NULL,
    product_id INTEGER NOT NULL,
    CONSTRAINT fk_pit_transaction FOREIGN KEY(transaction_id)
        REFERENCES transactions(transaction_id),
    CONSTRAINT fk_pit_product FOREIGN KEY(product_id)
        REFERENCES product(product_id)
);

INSERT INTO product_category (category_name) VALUES
    ('groceries'),
    ('cleaning'),
    ('development'),
    ('entertainment'),
    ('dining out'),
    ('transportation');

INSERT INTO product (product_name, product_category_id) VALUES
    ('restaurant', 5),
    ('potato', 1),
    ('course', 3);

INSERT INTO account_details (role) VALUES
    ('ROLE_ADMIN'),
    ('ROLE_USER');
