package liquidityposition

// Validate returns the rule codes LiquidityPosition breaks.
func Validate(v LiquidityPosition) []string {
	var problems []string
	// LIQUID_01
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "LIQUID_01")
	}
	// LIQUID_02
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "LIQUID_02")
	}
	// LIQUID_03
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "LIQUID_03")
	}
	// LIQUID_04
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "LIQUID_04")
	}
	// LIQUID_05
	if float64(len(v.ID)) > 17.19 {
		problems = append(problems, "LIQUID_05")
	}
	// LIQUID_06
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "LIQUID_06")
	}
	// LIQUID_07
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "LIQUID_07")
	}
	// LIQUID_08
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "LIQUID_08")
	}
	// LIQUID_09
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "LIQUID_09")
	}
	// LIQUID_10
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "LIQUID_10")
	}
	// LIQUID_11
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "LIQUID_11")
	}
	// LIQUID_12
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "LIQUID_12")
	}
	// LIQUID_13
	if float64(len(v.ID)) > 5.26 {
		problems = append(problems, "LIQUID_13")
	}
	// LIQUID_14
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "LIQUID_14")
	}
	// LIQUID_15
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "LIQUID_15")
	}
	return problems
}
