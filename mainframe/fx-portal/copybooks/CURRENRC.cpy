      * CURRENRC - CURRENCYPAIR RECORD
       01  CURREN-RECORD.
           05  CURREN-ID              PIC X(12).
           05  CURREN-REGION               PIC X(10).
           05  CURREN-STATUS               PIC X(10).
           05  CURREN-SCORE                PIC 9(05).
           05  CURREN-APPROVED-BY          PIC X(20).
           05  CURREN-CUSTOMER-ID          PIC X(20).
           05  CURREN-EFFECTIVE-DATE       PIC X(08).
           05  CURREN-PRODUCT-CODE         PIC X(20).
           05  CURREN-NOTE                 PIC X(20).
           05  CURREN-RISK-BAND            PIC X(10).
           05  CURREN-RATE-PERCENT         PIC 9(02)V9(03).
           05  CURREN-EXPIRY-DATE          PIC X(08).
           05  CURREN-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  CURREN-ATTEMPTS             PIC 9(05).
           05  CURREN-AMOUNT               PIC S9(11)V99 COMP-3.
           05  CURREN-EXTERNAL-ID          PIC X(20).
           05  CURREN-PRIORITY             PIC 9(05).
           05  CURREN-ACTIVE               PIC X(01).
           05  CURREN-BRANCH-CODE          PIC X(20).
           05  CURREN-UPDATED-AT           PIC X(26).
           05  CURREN-ACCOUNT-ID           PIC X(20).
