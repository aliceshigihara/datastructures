#include <stdio.h>

int MaximoR(int v[], int n){
    int x;
    if (n == 1)
        return v[0];
    else {
        int x = MaximoR(v, n - 1);
        if (x > v[n-1])
            return x;
        else
         return v[n-1];
    }
}

int main(){
    int vector[20];
    MaximoR(vector, 5);
}
