      * MORTGARC - MORTGAGECASE RECORD
       01  MORTGA-RECORD.
           05  MORTGA-ID              PIC X(12).
           05  MORTGA-CUSTOMER-ID          PIC X(20).
           05  MORTGA-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  MORTGA-APPROVED-BY          PIC X(20).
           05  MORTGA-REGION               PIC X(10).
           05  MORTGA-ATTEMPTS             PIC 9(05).
           05  MORTGA-PRIORITY             PIC 9(05).
           05  MORTGA-STATUS               PIC X(10).
           05  MORTGA-SCORE                PIC 9(05).
           05  MORTGA-CREATED-AT           PIC X(26).
           05  MORTGA-EXTERNAL-ID          PIC X(20).
           05  MORTGA-EXPIRY-DATE          PIC X(08).
           05  MORTGA-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  MORTGA-EFFECTIVE-DATE       PIC X(08).
           05  MORTGA-DUE-DATE             PIC X(08).
           05  MORTGA-CHANNEL              PIC X(10).
           05  MORTGA-RATE-PERCENT         PIC 9(02)V9(03).
           05  MORTGA-NOTE                 PIC X(20).
           05  MORTGA-ACCOUNT-ID           PIC X(20).
           05  MORTGA-TERM                 PIC 9(05).
           05  MORTGA-REASON-CODE          PIC X(20).
