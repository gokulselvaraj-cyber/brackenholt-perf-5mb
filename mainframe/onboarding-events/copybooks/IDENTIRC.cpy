      * IDENTIRC - IDENTITYCHECK RECORD
       01  IDENTI-RECORD.
           05  IDENTI-ID              PIC X(12).
           05  IDENTI-CURRENCY             PIC X(20).
           05  IDENTI-REFERENCE            PIC X(20).
           05  IDENTI-CHANNEL              PIC X(10).
           05  IDENTI-DUE-DATE             PIC X(08).
           05  IDENTI-ACTIVE               PIC X(01).
           05  IDENTI-EFFECTIVE-DATE       PIC X(08).
           05  IDENTI-EXPIRY-DATE          PIC X(08).
           05  IDENTI-REASON-CODE          PIC X(20).
           05  IDENTI-RATE-PERCENT         PIC 9(02)V9(03).
           05  IDENTI-REGION               PIC X(10).
           05  IDENTI-NOTE                 PIC X(20).
           05  IDENTI-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  IDENTI-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  IDENTI-AMOUNT               PIC S9(11)V99 COMP-3.
           05  IDENTI-CREATED-AT           PIC X(26).
           05  IDENTI-RISK-BAND            PIC X(10).
           05  IDENTI-ACCOUNT-ID           PIC X(20).
           05  IDENTI-UPDATED-AT           PIC X(26).
           05  IDENTI-TERM                 PIC 9(05).
           05  IDENTI-PRODUCT-CODE         PIC X(20).
