      * CREDITRC - CREDITDECISION RECORD
       01  CREDIT-RECORD.
           05  CREDIT-ID              PIC X(12).
           05  CREDIT-UPDATED-AT           PIC X(26).
           05  CREDIT-CREATED-AT           PIC X(26).
           05  CREDIT-REASON-CODE          PIC X(20).
           05  CREDIT-EXPIRY-DATE          PIC X(08).
           05  CREDIT-AMOUNT               PIC S9(11)V99 COMP-3.
           05  CREDIT-TERM                 PIC 9(05).
           05  CREDIT-REFERENCE            PIC X(20).
           05  CREDIT-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  CREDIT-RATE-PERCENT         PIC 9(02)V9(03).
           05  CREDIT-RISK-BAND            PIC X(10).
           05  CREDIT-CURRENCY             PIC X(20).
           05  CREDIT-EFFECTIVE-DATE       PIC X(08).
           05  CREDIT-REGION               PIC X(10).
           05  CREDIT-PRIORITY             PIC 9(05).
           05  CREDIT-CUSTOMER-ID          PIC X(20).
           05  CREDIT-ATTEMPTS             PIC 9(05).
           05  CREDIT-ACCOUNT-ID           PIC X(20).
           05  CREDIT-BRANCH-CODE          PIC X(20).
           05  CREDIT-SCORE                PIC 9(05).
           05  CREDIT-CHANNEL              PIC X(10).
