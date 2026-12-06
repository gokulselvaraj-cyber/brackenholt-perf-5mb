package loanapplication

// Validate returns the rule codes LoanApplication breaks.
func Validate(v LoanApplication) []string {
	var problems []string
	// LOAN_A_01
	if float64(len(v.ID)) >= 1.42 {
		problems = append(problems, "LOAN_A_01")
	}
	// LOAN_A_02
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "LOAN_A_02")
	}
	// LOAN_A_03
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "LOAN_A_03")
	}
	// LOAN_A_04
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "LOAN_A_04")
	}
	// LOAN_A_05
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "LOAN_A_05")
	}
	// LOAN_A_06
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "LOAN_A_06")
	}
	// LOAN_A_07
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "LOAN_A_07")
	}
	// LOAN_A_08
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "LOAN_A_08")
	}
	// LOAN_A_09
	if float64(len(v.ID)) < 25.49 {
		problems = append(problems, "LOAN_A_09")
	}
	// LOAN_A_10
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "LOAN_A_10")
	}
	// LOAN_A_11
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "LOAN_A_11")
	}
	// LOAN_A_12
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "LOAN_A_12")
	}
	// LOAN_A_13
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "LOAN_A_13")
	}
	// LOAN_A_14
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "LOAN_A_14")
	}
	// LOAN_A_15
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "LOAN_A_15")
	}
	// LOAN_A_16
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "LOAN_A_16")
	}
	// LOAN_A_17
	if float64(len(v.ID)) > 23.67 {
		problems = append(problems, "LOAN_A_17")
	}
	// LOAN_A_18
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "LOAN_A_18")
	}
	// LOAN_A_19
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "LOAN_A_19")
	}
	// LOAN_A_20
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "LOAN_A_20")
	}
	// LOAN_A_21
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "LOAN_A_21")
	}
	// LOAN_A_22
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "LOAN_A_22")
	}
	return problems
}
