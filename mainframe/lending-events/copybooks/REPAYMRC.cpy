      * REPAYMRC - REPAYMENT RECORD
       01  REPAYM-RECORD.
           05  REPAYM-ID              PIC X(12).
           05  REPAYM-DUE-DATE             PIC X(08).
           05  REPAYM-ATTEMPTS             PIC 9(05).
           05  REPAYM-BRANCH-CODE          PIC X(20).
           05  REPAYM-CREATED-AT           PIC X(26).
           05  REPAYM-ACCOUNT-ID           PIC X(20).
           05  REPAYM-AMOUNT               PIC S9(11)V99 COMP-3.
           05  REPAYM-CHANNEL              PIC X(10).
           05  REPAYM-EFFECTIVE-DATE       PIC X(08).
           05  REPAYM-UPDATED-AT           PIC X(26).
           05  REPAYM-RISK-BAND            PIC X(10).
           05  REPAYM-CUSTOMER-ID          PIC X(20).
           05  REPAYM-EXTERNAL-ID          PIC X(20).
           05  REPAYM-REFERENCE            PIC X(20).
           05  REPAYM-TERM                 PIC 9(05).
           05  REPAYM-PRODUCT-CODE         PIC X(20).
           05  REPAYM-NOTE                 PIC X(20).
           05  REPAYM-ACTIVE               PIC X(01).
           05  REPAYM-EXPIRY-DATE          PIC X(08).
           05  REPAYM-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  REPAYM-REASON-CODE          PIC X(20).
