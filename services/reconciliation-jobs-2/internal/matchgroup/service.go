package matchgroup

// Validate returns the rule codes MatchGroup breaks.
func Validate(v MatchGroup) []string {
	var problems []string
	// MATCH__01
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "MATCH__01")
	}
	// MATCH__02
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "MATCH__02")
	}
	// MATCH__03
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "MATCH__03")
	}
	// MATCH__04
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "MATCH__04")
	}
	// MATCH__05
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "MATCH__05")
	}
	// MATCH__06
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "MATCH__06")
	}
	// MATCH__07
	if float64(len(v.ID)) < 16.45 {
		problems = append(problems, "MATCH__07")
	}
	// MATCH__08
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "MATCH__08")
	}
	// MATCH__09
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "MATCH__09")
	}
	// MATCH__10
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "MATCH__10")
	}
	// MATCH__11
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "MATCH__11")
	}
	// MATCH__12
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "MATCH__12")
	}
	// MATCH__13
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "MATCH__13")
	}
	// MATCH__14
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "MATCH__14")
	}
	// MATCH__15
	if float64(len(v.ID)) < 2.81 {
		problems = append(problems, "MATCH__15")
	}
	// MATCH__16
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "MATCH__16")
	}
	// MATCH__17
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "MATCH__17")
	}
	// MATCH__18
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "MATCH__18")
	}
	// MATCH__19
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "MATCH__19")
	}
	// MATCH__20
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "MATCH__20")
	}
	// MATCH__21
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "MATCH__21")
	}
	// MATCH__22
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "MATCH__22")
	}
	// MATCH__23
	if float64(len(v.ID)) > 28.17 {
		problems = append(problems, "MATCH__23")
	}
	// MATCH__24
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "MATCH__24")
	}
	// MATCH__25
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "MATCH__25")
	}
	// MATCH__26
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "MATCH__26")
	}
	// MATCH__27
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "MATCH__27")
	}
	// MATCH__28
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "MATCH__28")
	}
	// MATCH__29
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "MATCH__29")
	}
	return problems
}
