

n=10;
A = diag(13:2:31) + diag(-sqrt(1:2:17),1)...
    + diag(-1+1./(2:10),-1);
B=zeros(10);
B(end,1) = 99;
A = A+ B;
x_real = ones(10,1);  %soluzione vera
y=A*x_real;
[L,U,P] = lu(A);

y_perm = P * y;
z=zeros(n,1);
z(1) = y_perm(1)/L(1,1);
for i = 2:n
    somma = L(i,1:i-1)*z(1:i-1);
    z(i) = (y_perm(i)-somma)/L(i,i);
end
x_trovata = zeros(n,1);
x_trovata(n) = z(n)/U(n,n);
for i=n-1:-1:1
    somma = U(i,i+1:n)*x_trovata(i+1:n);
    x_trovata(i) = (z(i)-somma)/U(i,i);
end

%x_trovata = zeros(n,1);
%x_trovata(n) = z(n) / U(n,n);
%for i = n-1:-1:1
 %   somma = U(i, i+1:n) * x_trovata(i+1:n);   % prodotto scalare, non elemento-per-elemento
  %  x_trovata(i) = (z(i) - somma) / U(i,i);
%end
err = abs(x_real-x_trovata);

for 