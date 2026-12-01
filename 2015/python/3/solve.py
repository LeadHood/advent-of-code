inp = open("./input.txt", "r").read()

positions={[0, 0]}
pos = [0, 0]
for c in inp:
    if c == '^':
        pos[1] += 1
    elif c == 'v':
        pos[1] -= 1
    elif c == '>':
        pos[0] += 1
    elif c == '<':
        pos[0] -= 1
    
    positions.add(pos)
