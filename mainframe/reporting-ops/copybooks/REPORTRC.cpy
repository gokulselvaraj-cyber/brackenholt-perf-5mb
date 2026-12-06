      * REPORTRC - REPORT RECORD
       01  REPORT-RECORD.
           05  REPORT-ID              PIC X(12).
           05  REPORT-APPROVED-BY          PIC X(20).
           05  REPORT-CURRENCY             PIC X(20).
           05  REPORT-RATE-PERCENT         PIC 9(02)V9(03).
           05  REPORT-REASON-CODE          PIC X(20).
           05  REPORT-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  REPORT-CREATED-AT           PIC X(26).
           05  REPORT-STATUS               PIC X(10).
           05  REPORT-SCORE                PIC 9(05).
           05  REPORT-PRODUCT-CODE         PIC X(20).
           05  REPORT-NOTE                 PIC X(20).
           05  REPORT-ACCOUNT-ID           PIC X(20).
           05  REPORT-EXPIRY-DATE          PIC X(08).
           05  REPORT-RISK-BAND            PIC X(10).
           05  REPORT-UPDATED-AT           PIC X(26).
           05  REPORT-REGION               PIC X(10).
           05  REPORT-EXTERNAL-ID          PIC X(20).
           05  REPORT-CHANNEL              PIC X(10).
           05  REPORT-CUSTOMER-ID          PIC X(20).
           05  REPORT-BRANCH-CODE          PIC X(20).
           05  REPORT-TERM                 PIC 9(05).
