function [x,k,xhist]=newton(f,df,x0,kmax,tol)
    if f(x0) ==0
        x=x0;
        k=0;
        xhist=x0;
        return
    end
    if df(x0) == 0
        error('Derivative is zero at the initial guess. Choose a different x0.');
    end
    x=NaN;
    k=0;
    xhist=NaN(1,kmax+1);

    xold = x0;
    xhist(1) = x0;
    scarto = tol+1;
    while k<kmax && abs(scarto)>=tol 
        k = k+1; 
        x = xold - f(xold)/df(xold);
        xhist(k+1)=x;
        scarto = abs(x-xold);
        xold = x;
    end
    xhist = xhist(1:k+1);
end