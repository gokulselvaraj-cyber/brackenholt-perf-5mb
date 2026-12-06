      * FXTRADRC - FXTRADE RECORD
       01  FXTRAD-RECORD.
           05  FXTRAD-ID              PIC X(12).
           05  FXTRAD-CUSTOMER-ID          PIC X(20).
           05  FXTRAD-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  FXTRAD-REASON-CODE          PIC X(20).
           05  FXTRAD-ATTEMPTS             PIC 9(05).
           05  FXTRAD-BRANCH-CODE          PIC X(20).
           05  FXTRAD-STATUS               PIC X(10).
           05  FXTRAD-EFFECTIVE-DATE       PIC X(08).
           05  FXTRAD-CHANNEL              PIC X(10).
           05  FXTRAD-RATE-PERCENT         PIC 9(02)V9(03).
           05  FXTRAD-ACTIVE               PIC X(01).
           05  FXTRAD-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  FXTRAD-UPDATED-AT           PIC X(26).
           05  FXTRAD-EXTERNAL-ID          PIC X(20).
           05  FXTRAD-APPROVED-BY          PIC X(20).
           05  FXTRAD-CURRENCY             PIC X(20).
           05  FXTRAD-REFERENCE            PIC X(20).
           05  FXTRAD-CREATED-AT           PIC X(26).
           05  FXTRAD-PRODUCT-CODE         PIC X(20).
           05  FXTRAD-RISK-BAND            PIC X(10).
           05  FXTRAD-ACCOUNT-ID           PIC X(20).
