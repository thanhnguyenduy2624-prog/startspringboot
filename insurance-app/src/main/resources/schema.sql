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
        CONSTRAINT CK_users_status   CHECK       (status IN ('ACTIVE', 'INACTIVE', 'LOCKED'))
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
