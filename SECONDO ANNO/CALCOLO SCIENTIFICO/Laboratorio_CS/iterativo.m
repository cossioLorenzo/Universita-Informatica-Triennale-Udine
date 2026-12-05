function [x,k,xhist]=iterativo(g,x0,kmax,tol)
    x=NaN;
    k=0;
    xhist=NaN(1,kmax+1);

    xold = x0;
    xhist(1) = x0;
    scarto = tol+1;
    while k<kmax && abs(scarto)>=tol 
        k = k+1;
        
        x = g(xold);
        xhist(k+1)=x;
        scarto = abs(x-xold);
        xold = x;
    end

    xhist = xhist(1:k+1);
end