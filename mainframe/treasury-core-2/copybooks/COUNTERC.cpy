      * COUNTERC - COUNTERPARTY RECORD
       01  COUNTE-RECORD.
           05  COUNTE-ID              PIC X(12).
           05  COUNTE-EXTERNAL-ID          PIC X(20).
           05  COUNTE-REGION               PIC X(10).
           05  COUNTE-ACTIVE               PIC X(01).
           05  COUNTE-REASON-CODE          PIC X(20).
           05  COUNTE-UPDATED-AT           PIC X(26).
           05  COUNTE-APPROVED-BY          PIC X(20).
           05  COUNTE-CURRENCY             PIC X(20).
           05  COUNTE-PRIORITY             PIC 9(05).
           05  COUNTE-ATTEMPTS             PIC 9(05).
           05  COUNTE-RISK-BAND            PIC X(10).
           05  COUNTE-PRODUCT-CODE         PIC X(20).
           05  COUNTE-ACCOUNT-ID           PIC X(20).
           05  COUNTE-EXPIRY-DATE          PIC X(08).
           05  COUNTE-BRANCH-CODE          PIC X(20).
           05  COUNTE-AMOUNT               PIC S9(11)V99 COMP-3.
           05  COUNTE-STATUS               PIC X(10).
           05  COUNTE-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  COUNTE-TERM                 PIC 9(05).
           05  COUNTE-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  COUNTE-RATE-PERCENT         PIC 9(02)V9(03).
