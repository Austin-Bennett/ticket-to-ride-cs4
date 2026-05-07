while True:
    print("Enter points:")

    res = []

    while True:
        inp = input("> ")
        if inp == "q":
            break
        vals = [float(i) for i in inp.split(" ")]
        res.append(vals)

    print("{")
    for l in res:
        print(f"{{ {{ {l[0]}f, {l[1]}f }}, {{ {l[2]}f, {l[3]}f }} }},")

    print("}")
