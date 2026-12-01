from collections import Counter
import operator

res = list(dict(sorted(dict(Counter(open("./input.txt").read().split("\n")[:-1])).items(), key= operator.itemgetter(1))).keys())
print(int(res[0]) * int(res[1]) * int(res[2]))



