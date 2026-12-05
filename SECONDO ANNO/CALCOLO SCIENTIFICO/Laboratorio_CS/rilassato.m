function [x,niter,xhist]=rilassato(A,b,x0,tol,maxiter,omega)
% [x,niter,xhist]=rilassato(A,b,x0,tol,maxiter)
% calcola la soluzione di un sistema lineare con il metodo di Gauss-Seidel
% rilassato
%
% INPUT:
% A, b: matrice e termine noto del sistema lineare (Ax=b)
% x0: approssimazione iniziale della soluzione
% tol: tolleranza per il criterio di arresto basato sull'incremento in
%      senso assoluto
% maxiter: numero massimo di iterazioni
% omega: parametro di rilassamento
%
% OUTPUT:
% x: soluzione approssimata
% niter: numero di iterazioni compiute
% xhist: approssimazioni successive della soluzione, una per colonna,
%        inclusi x0 e x

k=1;
x=x0;
n=length(x0);
xhist=NaN(n,maxiter+1);
xhist(:,1)=x0;
xprec=Inf*x;

while k<=maxiter && norm(x-xprec) >= tol
    xprec=x;
    for i=1:n
        x(i)=(1-omega)*xprec(i)+...
            omega*(b(i)...
            -A(i,1:i-1)...
            *x(1:i-1)...
            -A(i,i+1:end)...
            *xprec(i+1:end))...
            /A(i,i);
    end
    k=k+1;
    xhist(:,k)=x;
end

niter=k-1;
xhist=xhist(:,1:k);

end
