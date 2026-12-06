      * REDEMPRC - REDEMPTION RECORD
       01  REDEMP-RECORD.
           05  REDEMP-ID              PIC X(12).
           05  REDEMP-CURRENCY             PIC X(20).
           05  REDEMP-AMOUNT               PIC S9(11)V99 COMP-3.
           05  REDEMP-REFERENCE            PIC X(20).
           05  REDEMP-CHANNEL              PIC X(10).
           05  REDEMP-EXPIRY-DATE          PIC X(08).
           05  REDEMP-REGION               PIC X(10).
           05  REDEMP-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  REDEMP-APPROVED-BY          PIC X(20).
           05  REDEMP-NOTE                 PIC X(20).
           05  REDEMP-STATUS               PIC X(10).
           05  REDEMP-UPDATED-AT           PIC X(26).
           05  REDEMP-RISK-BAND            PIC X(10).
           05  REDEMP-ACTIVE               PIC X(01).
           05  REDEMP-CREATED-AT           PIC X(26).
           05  REDEMP-BRANCH-CODE          PIC X(20).
           05  REDEMP-EFFECTIVE-DATE       PIC X(08).
           05  REDEMP-PRIORITY             PIC 9(05).
           05  REDEMP-ACCOUNT-ID           PIC X(20).
           05  REDEMP-ATTEMPTS             PIC 9(05).
           05  REDEMP-DUE-DATE             PIC X(08).
