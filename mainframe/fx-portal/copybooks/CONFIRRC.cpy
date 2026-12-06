      * CONFIRRC - CONFIRMATION RECORD
       01  CONFIR-RECORD.
           05  CONFIR-ID              PIC X(12).
           05  CONFIR-ATTEMPTS             PIC 9(05).
           05  CONFIR-RISK-BAND            PIC X(10).
           05  CONFIR-ACCOUNT-ID           PIC X(20).
           05  CONFIR-CREATED-AT           PIC X(26).
           05  CONFIR-PRIORITY             PIC 9(05).
           05  CONFIR-EXPIRY-DATE          PIC X(08).
           05  CONFIR-STATUS               PIC X(10).
           05  CONFIR-RATE-PERCENT         PIC 9(02)V9(03).
           05  CONFIR-BRANCH-CODE          PIC X(20).
           05  CONFIR-APPROVED-BY          PIC X(20).
           05  CONFIR-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  CONFIR-NOTE                 PIC X(20).
           05  CONFIR-UPDATED-AT           PIC X(26).
           05  CONFIR-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  CONFIR-PRODUCT-CODE         PIC X(20).
           05  CONFIR-CHANNEL              PIC X(10).
           05  CONFIR-REASON-CODE          PIC X(20).
           05  CONFIR-EFFECTIVE-DATE       PIC X(08).
           05  CONFIR-SCORE                PIC 9(05).
           05  CONFIR-REFERENCE            PIC X(20).
