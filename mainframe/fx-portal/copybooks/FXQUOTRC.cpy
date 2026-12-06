      * FXQUOTRC - FXQUOTE RECORD
       01  FXQUOT-RECORD.
           05  FXQUOT-ID              PIC X(12).
           05  FXQUOT-CUSTOMER-ID          PIC X(20).
           05  FXQUOT-EXTERNAL-ID          PIC X(20).
           05  FXQUOT-PRIORITY             PIC 9(05).
           05  FXQUOT-RISK-BAND            PIC X(10).
           05  FXQUOT-PRODUCT-CODE         PIC X(20).
           05  FXQUOT-AMOUNT               PIC S9(11)V99 COMP-3.
           05  FXQUOT-ATTEMPTS             PIC 9(05).
           05  FXQUOT-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  FXQUOT-EXPIRY-DATE          PIC X(08).
           05  FXQUOT-SCORE                PIC 9(05).
           05  FXQUOT-APPROVED-BY          PIC X(20).
           05  FXQUOT-CREATED-AT           PIC X(26).
           05  FXQUOT-ACTIVE               PIC X(01).
           05  FXQUOT-CURRENCY             PIC X(20).
           05  FXQUOT-EFFECTIVE-DATE       PIC X(08).
           05  FXQUOT-REGION               PIC X(10).
           05  FXQUOT-UPDATED-AT           PIC X(26).
           05  FXQUOT-ACCOUNT-ID           PIC X(20).
           05  FXQUOT-NOTE                 PIC X(20).
           05  FXQUOT-CHANNEL              PIC X(10).
