from collections import Counter

c = Counter(open("./input.txt").read().split("\n")).most_common(3)
print(int(c[0][0]) * int(c[1][0]) * int(c[2][0]))

