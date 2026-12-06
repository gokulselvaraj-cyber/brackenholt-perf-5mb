       IDENTIFICATION DIVISION.
       PROGRAM-ID.    RIOFF7F.
      *================================================================
      * RIOFF7F - OFFER VALIDATION (REWARDS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY OFFERRC.
       WORKING-STORAGE SECTION.
       01  WS-EOF                        PIC X VALUE 'N'.
       01  WS-READ                       PIC 9(09) VALUE ZERO.
       01  WS-FAILED                     PIC 9(09) VALUE ZERO.
       PROCEDURE DIVISION.
       0000-MAIN.
           OPEN INPUT IN-FILE
           PERFORM UNTIL WS-EOF = 'Y'
              READ IN-FILE
                 AT END MOVE 'Y' TO WS-EOF
                 NOT AT END
                    ADD 1 TO WS-READ
                    PERFORM 1000-CHECK
              END-READ
           END-PERFORM
           CLOSE IN-FILE
           DISPLAY 'RIOFF7F READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * OFFER_01
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_02
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_03
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_04
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_05
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_06
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_07
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_08
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_09
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_10
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_11
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_12
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_13
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_14
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_15
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_16
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_17
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_18
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_19
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_20
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_21
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_22
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_23
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_24
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_25
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_26
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_27
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_28
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_29
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_30
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
