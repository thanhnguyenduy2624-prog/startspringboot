IF OBJECT_ID('dbo.users', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.users (
        id            BIGINT          NOT NULL IDENTITY(1,1),
        username      NVARCHAR(100)   NOT NULL,
        full_name     NVARCHAR(255)   NULL,
        email         NVARCHAR(255)   NULL,
        phone         NVARCHAR(20)    NULL,
        password_hash NVARCHAR(500)   NOT NULL,
        status        NVARCHAR(20)    NOT NULL DEFAULT 'ACTIVE',
        CONSTRAINT PK_users          PRIMARY KEY (id),
        CONSTRAINT UQ_users_username UNIQUE      (username),
        CONSTRAINT UQ_users_email    UNIQUE      (email),
        CONSTRAINT CK_users_status   CHECK       (status IN ('ACTIVE', 'INACTIVE', 'LOCKEDIF OBJECT_ID(''dbo.users'', ''U'') IS NULL

'))
    )
END
GO
IF OBJECT_ID('dbo.customers', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.customers (
        id            BIGINT          NOT NULL IDENTITY(1,1),
        customer_type NVARCHAR(20)    NOT NULL,
        full_name     NVARCHAR(255)   NULL,
        company_name  NVARCHAR(255)   NULL,
        dob           DATE            NULL,
        tax_code      NVARCHAR(50)    NULL,
        gender        NVARCHAR(10)    NULL,
        identity_no   NVARCHAR(50)    NULL,
        phone         NVARCHAR(20)    NULL,
        email         NVARCHAR(255)   NULL,
        address       NVARCHAR(500)   NULL,
        status        NVARCHAR(20)    NOT NULL DEFAULT 'ACTIVE',
        CONSTRAINT PK_customers             PRIMARY KEY (id),
        CONSTRAINT UQ_customers_identity_no UNIQUE      (identity_no),
        CONSTRAINT CK_customers_type        CHECK       (customer_type IN ('INDIVIDUAL', 'CORPORATE')),
        CONSTRAINT CK_customers_gender      CHECK       (gender IN ('MALE', 'FEMALE') OR gender IS NULL),
        CONSTRAINT CK_customers_status      CHECK       (status IN ('ACTIVE', 'INACTIVE'))
    )
END
GO

IF OBJECT_ID('dbo.products', 'U') IS NULL
BEGIN
CREATE TABLE dbo.products (
                              id BIGINT IDENTITY(1,1) PRIMARY KEY,

                              name NVARCHAR(255) NOT NULL,
                              code NVARCHAR(100) NOT NULL UNIQUE,
                              type NVARCHAR(50) NOT NULL, -- LIFE / HEALTH / VEHICLE

                              description NVARCHAR(MAX),

                              base_price DECIMAL(18,2),
                              min_premium DECIMAL(18,2),
                              max_premium DECIMAL(18,2),

                              age_min INT,
                              age_max INT,
                              gender NVARCHAR(20), -- ALL / MALE / FEMALE

                              coverage_amount DECIMAL(18,2),
                              duration_months INT,

                              status NVARCHAR(20) DEFAULT 'ACTIVE',

                              created_at DATETIME DEFAULT GETDATE(),
                              updated_at DATETIME DEFAULT GETDATE()
)
END
GO

IF OBJECT_ID('dbo.product_rider', 'U') IS NULL
BEGIN
CREATE TABLE product_rider (
                               id BIGINT IDENTITY(1,1) PRIMARY KEY,

                               product_id BIGINT NOT NULL,
                               name NVARCHAR(255) NOT NULL,
                               price DECIMAL(18,2),

                               created_at DATETIME DEFAULT GETDATE(),

                               CONSTRAINT fk_rider_product
                                   FOREIGN KEY (product_id)
                                       REFERENCES products(id)
                                       ON DELETE CASCADE
)
END
GO

IF OBJECT_ID('dbo.product_vehicle_info', 'U') IS NULL
BeGIN
CREATE TABLE product_vehicle_info (
                                      id BIGINT IDENTITY(1,1) PRIMARY KEY,

                                      product_id BIGINT NOT NULL UNIQUE,

                                      vehicle_type NVARCHAR(100), -- Car / Bike
                                      engine_capacity NVARCHAR(50),

                                      created_at DATETIME DEFAULT GETDATE(),

                                      CONSTRAINT fk_vehicle_product
                                          FOREIGN KEY (product_id)
                                              REFERENCES products(id)
                                              ON DELETE CASCADE
)
END
GO
