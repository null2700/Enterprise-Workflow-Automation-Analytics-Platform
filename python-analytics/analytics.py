import csv

total = 0
approved = 0

with open('../data/requests.csv') as f:
    reader = csv.reader(f)
    for row in reader:
        total += 1
        if row[2] == 'APPROVED':
            approved += 1

print("Total Requests:", total)
print("Approved Requests:", approved)
print("Process Efficiency:", round((approved/total)*100, 2), "%")
