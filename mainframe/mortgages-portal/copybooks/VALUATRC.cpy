      * VALUATRC - VALUATION RECORD
       01  VALUAT-RECORD.
           05  VALUAT-ID              PIC X(12).
           05  VALUAT-AMOUNT               PIC S9(11)V99 COMP-3.
           05  VALUAT-CURRENCY             PIC X(20).
           05  VALUAT-PRIORITY             PIC 9(05).
           05  VALUAT-APPROVED-BY          PIC X(20).
           05  VALUAT-PRODUCT-CODE         PIC X(20).
           05  VALUAT-ACCOUNT-ID           PIC X(20).
           05  VALUAT-STATUS               PIC X(10).
           05  VALUAT-BRANCH-CODE          PIC X(20).
           05  VALUAT-CREATED-AT           PIC X(26).
           05  VALUAT-CHANNEL              PIC X(10).
           05  VALUAT-NOTE                 PIC X(20).
           05  VALUAT-REFERENCE            PIC X(20).
           05  VALUAT-REASON-CODE          PIC X(20).
           05  VALUAT-TERM                 PIC 9(05).
           05  VALUAT-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  VALUAT-RATE-PERCENT         PIC 9(02)V9(03).
           05  VALUAT-EXTERNAL-ID          PIC X(20).
           05  VALUAT-REGION               PIC X(10).
           05  VALUAT-ATTEMPTS             PIC 9(05).
           05  VALUAT-ACTIVE               PIC X(01).
