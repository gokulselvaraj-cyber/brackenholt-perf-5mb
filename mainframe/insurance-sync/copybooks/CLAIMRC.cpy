      * CLAIMRC - CLAIM RECORD
       01  CLAIM-RECORD.
           05  CLAIM-ID              PIC X(12).
           05  CLAIM-CHANNEL               PIC X(10).
           05  CLAIM-EFFECTIVE-DATE        PIC X(08).
           05  CLAIM-DUE-DATE              PIC X(08).
           05  CLAIM-PRIORITY              PIC 9(05).
           05  CLAIM-STATUS                PIC X(10).
           05  CLAIM-TERM                  PIC 9(05).
           05  CLAIM-PRODUCT-CODE          PIC X(20).
           05  CLAIM-CUSTOMER-ID           PIC X(20).
           05  CLAIM-LIMIT-AMOUNT          PIC S9(11)V99 COMP-3.
           05  CLAIM-EXPIRY-DATE           PIC X(08).
           05  CLAIM-FEE-AMOUNT            PIC S9(11)V99 COMP-3.
           05  CLAIM-CREATED-AT            PIC X(26).
           05  CLAIM-RATE-PERCENT          PIC 9(02)V9(03).
           05  CLAIM-ACCOUNT-ID            PIC X(20).
           05  CLAIM-EXTERNAL-ID           PIC X(20).
           05  CLAIM-ATTEMPTS              PIC 9(05).
           05  CLAIM-REFERENCE             PIC X(20).
           05  CLAIM-RISK-BAND             PIC X(10).
           05  CLAIM-SCORE                 PIC 9(05).
           05  CLAIM-APPROVED-BY           PIC X(20).
