      * EXTRACRC - EXTRACT RECORD
       01  EXTRAC-RECORD.
           05  EXTRAC-ID              PIC X(12).
           05  EXTRAC-REASON-CODE          PIC X(20).
           05  EXTRAC-RISK-BAND            PIC X(10).
           05  EXTRAC-EFFECTIVE-DATE       PIC X(08).
           05  EXTRAC-CHANNEL              PIC X(10).
           05  EXTRAC-EXPIRY-DATE          PIC X(08).
           05  EXTRAC-ATTEMPTS             PIC 9(05).
           05  EXTRAC-REGION               PIC X(10).
           05  EXTRAC-CUSTOMER-ID          PIC X(20).
           05  EXTRAC-STATUS               PIC X(10).
           05  EXTRAC-TERM                 PIC 9(05).
           05  EXTRAC-DUE-DATE             PIC X(08).
           05  EXTRAC-ACTIVE               PIC X(01).
           05  EXTRAC-AMOUNT               PIC S9(11)V99 COMP-3.
           05  EXTRAC-CURRENCY             PIC X(20).
           05  EXTRAC-BRANCH-CODE          PIC X(20).
           05  EXTRAC-ACCOUNT-ID           PIC X(20).
           05  EXTRAC-NOTE                 PIC X(20).
           05  EXTRAC-EXTERNAL-ID          PIC X(20).
           05  EXTRAC-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  EXTRAC-CREATED-AT           PIC X(26).
