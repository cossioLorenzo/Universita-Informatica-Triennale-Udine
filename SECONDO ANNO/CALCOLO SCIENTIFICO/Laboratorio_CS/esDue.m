function [res,x,x_value,k,teorici] = esDue(f,n,a,b,ordine)
    t = linspace(a,b,n);
    t = t';
    y = f(t);
    y = y + 0.5*(rand(size(y))-0.5);
    A = ones(n,ordine);
    for i=2:ordine 
        A(:,i) = t.^(i-1);
    end
    [Q,R] = qr(A);
    d = Q'*y;
    d1 = d(1:ordine);
    d2 = d(ordine+1:end);
    R1 = R(1:ordine,:);
    x=zeros(ordine,1);
    x(end) = d1(end)/R1(end,end);
    for i=ordine-1:-1:1 
        x(i) = (d1(i) - R1(i,i+1:end)*x(i+1:end))/R1(i,i);
    end
    res = norm(d2);
    %%dentro x sono salvati i coefficienti del polinomio
    %%troviamo radice positiva con newton raphson
    %%[x,x_hist,h_err,p] = newtonHomeMade(f,df,x0, tol,k_max);
    tol = 1e-14;
    kmax = 30;
    x0 = 15;
    k=1;
    err = tol +1;
    x_value = x0;
    while k<=kmax && err > tol 
        xold = x_value;
        p = x(end);
        dp = x(end);
        for i=ordine-1:-1:2
            p = p*xold+x(i);
            dp = dp*xold+p;
        end
        p = p*xold+x(1);
        x_value = xold - (p/dp);
        err = abs(x_value-xold);
        k = k+1;
    end
    teorici = polyfit(t, y, 2);
end 