      * NETTINRC - NETTING RECORD
       01  NETTIN-RECORD.
           05  NETTIN-ID              PIC X(12).
           05  NETTIN-SCORE                PIC 9(05).
           05  NETTIN-RATE-PERCENT         PIC 9(02)V9(03).
           05  NETTIN-CUSTOMER-ID          PIC X(20).
           05  NETTIN-BRANCH-CODE          PIC X(20).
           05  NETTIN-CHANNEL              PIC X(10).
           05  NETTIN-EFFECTIVE-DATE       PIC X(08).
           05  NETTIN-AMOUNT               PIC S9(11)V99 COMP-3.
           05  NETTIN-APPROVED-BY          PIC X(20).
           05  NETTIN-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  NETTIN-NOTE                 PIC X(20).
           05  NETTIN-DUE-DATE             PIC X(08).
           05  NETTIN-ACCOUNT-ID           PIC X(20).
           05  NETTIN-REGION               PIC X(10).
           05  NETTIN-REFERENCE            PIC X(20).
           05  NETTIN-ATTEMPTS             PIC 9(05).
           05  NETTIN-PRIORITY             PIC 9(05).
           05  NETTIN-PRODUCT-CODE         PIC X(20).
           05  NETTIN-CREATED-AT           PIC X(26).
           05  NETTIN-REASON-CODE          PIC X(20).
           05  NETTIN-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
