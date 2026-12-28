
import numpy as np # linear algebra
import pandas as pd # data processing, CSV file I/O (e.g. pd.read_csv)

import os

df= pd.read_csv('featureVectorforaccuracy.csv')
df

import seaborn as sns
import matplotlib.pyplot as plt
from sklearn.metrics import confusion_matrix, accuracy_score, precision_score, recall_score, f1_score


y=df['label']
X=df.drop('label',axis=1)

from sklearn.model_selection import train_test_split,GridSearchCV# splitting the data for training and testing
X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.3,random_state=0)

# ////////////////////////////////  Random Forest   ////////////////////////////////////////
from sklearn.ensemble import RandomForestClassifier

clf=RandomForestClassifier(n_estimators=20,max_depth=5,bootstrap=False,random_state=0)
clf.fit(X_train,y_train)


y_pred=clf.predict(X_test)

# rfaccuracy = accuracy_score(y_test, y_pred)
rfcm = confusion_matrix(y_test, y_pred)
# Compute accuracy score
rfaccuracy = accuracy_score(y_test, y_pred)

# Compute precision
rfprecision = precision_score(y_test, y_pred)

# Compute recall
rfrecall = recall_score(y_test, y_pred)

# Compute F1 score
rff1 = f1_score(y_test, y_pred)



# //////////////////////////////////    SVM      //////////////////////////////////////////

from sklearn.svm import SVC

# Create a SVM classifier object
clf = SVC(kernel='linear')

# Train the SVM classifier using the training data
clf.fit(X_train, y_train)

# Make predictions using the testing data
y_pred = clf.predict(X_test)

# Calculate the accuracy of the SVM classifier
svmaccuracy = accuracy_score(y_test, y_pred)

# rfaccuracy = accuracy_score(y_test, y_pred)
svmcm = confusion_matrix(y_test, y_pred)
# Compute accuracy score
svmaccuracy = accuracy_score(y_test, y_pred)

# Compute precision
svmprecision = precision_score(y_test, y_pred)

# Compute recall
svmrecall = recall_score(y_test, y_pred)

# Compute F1 score
svmf1 = f1_score(y_test, y_pred)




# /////////////////////////////////    Logistic  //////////////////////////////////////////


from sklearn.linear_model import LogisticRegression 

# Create a logistic regression classifier object
clf = LogisticRegression(random_state=0, solver='lbfgs', multi_class='multinomial')

# Train the logistic regression classifier using the training data
clf.fit(X_train, y_train)

# Make predictions using the testing data
y_pred = clf.predict(X_test)

# Calculate the accuracy of the logistic regression classifier
lraccuracy = accuracy_score(y_test, y_pred)


# rfaccuracy = accuracy_score(y_test, y_pred)
lrcm = confusion_matrix(y_test, y_pred)
# Compute accuracy score
lraccuracy = accuracy_score(y_test, y_pred)

# Compute precision
lrprecision = precision_score(y_test, y_pred)

# Compute recall
lrrecall = recall_score(y_test, y_pred)

# Compute F1 score
lrf1 = f1_score(y_test, y_pred)


# /////////////////////////////  Accuracy ////////////////////////////////////////
print("==================== Random Forest ===================")
print('RF Confusion Matrix:\n', rfcm)
print('RF Accuracy:', rfaccuracy)
print('RF Presion:', rfprecision)
print('RF Recall:', rfrecall)
print('RF F1:', rff1)

print("==================== SVM ===================")
print('SVM Confusion Matrix:\n', svmcm)
print('SVM Accuracy:',svmaccuracy)
print('SVM Presion:', svmprecision)
print('SVM Recall:', svmrecall)
print('SVM F1:', svmf1)

print("==================== Logestic Regression ===================")
print('LR Confusion Matrix: \n', lrcm)
print('LR Accuracy:', lraccuracy)
print('LR Presion:', lrprecision)
print('LR Recall:', lrrecall)
print('LR F1:', lrf1)

# print('SVM Accuracy:', svmaccuracy)
# print('LR Accuracy:', lraccuracy)



import matplotlib.pyplot as plt
  
# x axis values
x = ["RF","SVM","LR"]
# corresponding y axis values
y = [rfaccuracy*100,svmaccuracy*100,lraccuracy*100]
  
# plotting the points 
plt.plot(x, y)
  
# naming the x axis
plt.xlabel('x - axis')
# naming the y axis
plt.ylabel('y - axis')
  
# giving a title to my graph
plt.title('Text Detetion!')
  
# function to show the plot
plt.show()
