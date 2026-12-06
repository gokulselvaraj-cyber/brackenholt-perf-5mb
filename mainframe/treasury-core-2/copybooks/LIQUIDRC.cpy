      * LIQUIDRC - LIQUIDITYPOSITION RECORD
       01  LIQUID-RECORD.
           05  LIQUID-ID              PIC X(12).
           05  LIQUID-CHANNEL              PIC X(10).
           05  LIQUID-REGION               PIC X(10).
           05  LIQUID-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  LIQUID-ACTIVE               PIC X(01).
           05  LIQUID-AMOUNT               PIC S9(11)V99 COMP-3.
           05  LIQUID-EXPIRY-DATE          PIC X(08).
           05  LIQUID-NOTE                 PIC X(20).
           05  LIQUID-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  LIQUID-CURRENCY             PIC X(20).
           05  LIQUID-ACCOUNT-ID           PIC X(20).
           05  LIQUID-APPROVED-BY          PIC X(20).
           05  LIQUID-EXTERNAL-ID          PIC X(20).
           05  LIQUID-REASON-CODE          PIC X(20).
           05  LIQUID-SCORE                PIC 9(05).
           05  LIQUID-DUE-DATE             PIC X(08).
           05  LIQUID-CREATED-AT           PIC X(26).
           05  LIQUID-UPDATED-AT           PIC X(26).
           05  LIQUID-PRODUCT-CODE         PIC X(20).
           05  LIQUID-PRIORITY             PIC 9(05).
           05  LIQUID-REFERENCE            PIC X(20).
