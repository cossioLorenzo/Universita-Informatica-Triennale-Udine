A = [1 -1 2; 0 2 1; -1 -1 3];
v = [1 4 1]';
bcorretto = A*v;
n = size(A,1);
m=size(A,2);
y = zeros(n,1);
for i=1:n
    for j=1:m 
        y(i) = y(i) + A(i,j)*v(j);
    end
end
f = @(x)x^2-4;
xhist = Nan(1,10);

tol = 1e-9;
err = tol+1; 
k=1;
x = 1;
while k <= 10 & err > tol
    xhist(k) = x;
    x = x - f/df; 
    k = k+1;
end  

xhist = xhist(1:k);