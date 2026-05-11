-- Create tenants table
CREATE TABLE tb_tenant
(
    id   BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);
insert into tb_tenant (name) values ('tenant_1');
insert into tb_tenant (name) values ('tenant_2');

-- Initialize tenant_1 schema
CREATE SCHEMA IF NOT EXISTS tenant_1;
CREATE TABLE tenant_1.tb_person
(
    id         BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name  VARCHAR(100) NOT NULL
);
insert into tenant_1.tb_person (first_name, last_name) values ('John', 'Smith');

-- Initialize tenant_2 schema
CREATE SCHEMA IF NOT EXISTS tenant_2;
CREATE TABLE tenant_2.tb_person
(
    id         BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name  VARCHAR(100) NOT NULL
);
insert into tenant_2.tb_person (first_name, last_name) values ('Ana', 'Garcia');