package plan

// Validate returns the rule codes Plan breaks.
func Validate(v Plan) []string {
	var problems []string
	// PLAN_01
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PLAN_01")
	}
	// PLAN_02
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "PLAN_02")
	}
	// PLAN_03
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "PLAN_03")
	}
	// PLAN_04
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "PLAN_04")
	}
	// PLAN_05
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PLAN_05")
	}
	// PLAN_06
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "PLAN_06")
	}
	// PLAN_07
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "PLAN_07")
	}
	// PLAN_08
	if float64(len(v.ID)) < 20.67 {
		problems = append(problems, "PLAN_08")
	}
	// PLAN_09
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "PLAN_09")
	}
	// PLAN_10
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "PLAN_10")
	}
	// PLAN_11
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "PLAN_11")
	}
	// PLAN_12
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "PLAN_12")
	}
	// PLAN_13
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "PLAN_13")
	}
	// PLAN_14
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "PLAN_14")
	}
	// PLAN_15
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "PLAN_15")
	}
	return problems
}
