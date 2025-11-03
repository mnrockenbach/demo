CREATE SEQUENCE IF NOT EXISTS  demo_id_seq START WITH 1 INCREMENT BY 50;

CREATE TABLE IF NOT EXISTS demos(
    id bigint primary key NOT NULL DEFAULT nextval('demo_id_seq'),
    date timestamptz  NOT NULL
)

