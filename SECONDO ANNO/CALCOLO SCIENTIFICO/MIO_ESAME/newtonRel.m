function[x,p] = newtonRel(f,df,x0,kmax,tol)
k = 1;
x = x0;
errore = tol + 1;
err_hist = zeros(1,kmax);
while k<=kmax && errore >= tol 
    xold = x;
    x = xold - f(xold)/df(xold);
    errore = abs((x-xold)/xold);
    err_hist(k) = errore;
    k = k+1;
end
err_hist = err_hist(1:k-1);
err1 = err_hist(1:end-1);
err2 = err_hist(2:end);
p = log(err2)./log(err1);

end