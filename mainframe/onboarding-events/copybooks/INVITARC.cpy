      * INVITARC - INVITATION RECORD
       01  INVITA-RECORD.
           05  INVITA-ID              PIC X(12).
           05  INVITA-CHANNEL              PIC X(10).
           05  INVITA-EXTERNAL-ID          PIC X(20).
           05  INVITA-ACTIVE               PIC X(01).
           05  INVITA-EFFECTIVE-DATE       PIC X(08).
           05  INVITA-REASON-CODE          PIC X(20).
           05  INVITA-CURRENCY             PIC X(20).
           05  INVITA-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  INVITA-DUE-DATE             PIC X(08).
           05  INVITA-BRANCH-CODE          PIC X(20).
           05  INVITA-RISK-BAND            PIC X(10).
           05  INVITA-STATUS               PIC X(10).
           05  INVITA-EXPIRY-DATE          PIC X(08).
           05  INVITA-ACCOUNT-ID           PIC X(20).
           05  INVITA-REGION               PIC X(10).
           05  INVITA-ATTEMPTS             PIC 9(05).
           05  INVITA-CUSTOMER-ID          PIC X(20).
           05  INVITA-UPDATED-AT           PIC X(26).
           05  INVITA-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  INVITA-AMOUNT               PIC S9(11)V99 COMP-3.
           05  INVITA-REFERENCE            PIC X(20).
