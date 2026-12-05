function [A,x_trovato, err, x_bis,err2] = simul_matlab(a,b,c,n)
%A è tridiagionale
A = diag(a+1./(2:1:n),-1) + diag((b:2:2*(n-1)+b)) + diag(-sqrt(c:2:2*(n-2)+c),1); 
B=zeros(n);
B(end,1) = 99; %% o altro valore passato in input
A=A+B; %combinazione delle matrice. Ora A è la matrice cercata
x = ones(n,1); %soluzione esatta
%si calcola y
y = A *x;
%si calcola fattorizzazione PA = LU attraverso opportuno comando:
[L,U,P] = lu(A);
% PA = LU quindi LUx = Py. Sia y_perm = Py, allora si calcola:
% Lz = Py poi Ux = z. Il primo si fa con sostituzione in avanti, il secondo
% sistema per sostituzione all'indietro
%calcolo y_perm
y_perm = P*y;
z = zeros(n,1);
x_trovato = zeros(n,1);
z(1) = y_perm(1);
for i=2:n-1
    z(i) = y_perm(i)-L(i,i-1)*z(i-1);
end
z(n) = y_perm(n) - L(n,1:n-1)*z(1:n-1);

%ora cerco x_trovato
x_trovato(n) = z(n) / U(n,n);
for i=n-1:-1:1
    x_trovato(i) = (z(i) - U(i,i+1:n)*x_trovato(i+1:n))/U(i,i);
end
err = abs(x-x_trovato);


%A = P'LU
%U'L'Px = y
A_trasposta = A';
y_bis = A_trasposta * ones(n,1);
x_bis = zeros(n,1);
U_tras = U'; %u diventa triangolare inf
L_tras = L'; %L_tras è unitriangolare superiore
% si calcola prima zz, con U_tras*zz = y_bis
%poi w con L_tras*w = zz
%infine x_bis con Px_bis = w
zz = zeros(n,1);
zz(1) = y_bis(1) / U_tras(1,1);
for i=2:n
    zz(i) = (y_bis(i) - U_tras(i,1:i-1)*zz(1:i-1))/U_tras(i,i);
end
w = zeros(n,1);
w(n) = zz(n);
for i= n-1:-1:1
    w(i) = zz(i) - L_tras(i,1+i:n) *w(i+1:n);
end
x_bis = P' * w;
err2 = abs(x_bis - x);
end