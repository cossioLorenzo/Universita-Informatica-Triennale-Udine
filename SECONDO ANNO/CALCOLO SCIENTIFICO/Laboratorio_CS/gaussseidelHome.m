function [hist, x] = gaussseidelHome(A,b,x0,kmax, tol) 
    n = size(A,1);
    hist = NaN(n,kmax+1);
    hist(:,1) = x0;
    x = x0;
    k = 1;
    xprec = NaN(n,1);
    err = tol+1;
    while k<=kmax && err>=tol 
        xprec = x;
        for i=1:n 
            x(i) = (b(i)...
                -A(i,1:i-1)*x(1:i-1)...
                -A(i,i+1:end)*xprec(i+1:end))/A(i,i);
        end
        k = k+1;
        hist(:,k) = x;
        err = norm(x-xprec);
    end
    if k<=kmax
        hist = hist(:,1:k);
    end
end